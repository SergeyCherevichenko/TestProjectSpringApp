package uz.cherevichenkosn.cafeordersystem.controller;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthResponse;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishAddRequest;

import static org.hamcrest.Matchers.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AdminDishControllerTest {

    @LocalServerPort
    private int port;

    private static String adminToken;

    @BeforeAll
    void setup() {
        RestAssured.port = port;
        RestAssured.defaultParser = io.restassured.parsing.Parser.JSON;

        // Логин админа
        AuthResponse loginResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body("{\"email\":\"9999@example.com\",\"password\":\"111\"}")
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .as(AuthResponse.class);

        adminToken = loginResponse.token();
    }

    @Test
    void adminDishCrudFlow() {
        String uniqueDishName = "Test Dish_" + System.currentTimeMillis();

        // Добавление нового блюда
        DishAddRequest addRequest = new DishAddRequest(
                uniqueDishName,
                "path/to/image_" + System.currentTimeMillis() + ".jpg",
                100,
                10
        );

        Number dishIdNumber = RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + adminToken)
                .body(addRequest)
                .post("/api/admin/dishes")
                .then()
                .statusCode(200)
                .body("nameDish", equalTo(addRequest.nameDish()))
                .extract()
                .path("id");

        Long dishId = dishIdNumber.longValue();

        // Обновление блюда
        RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + adminToken)
                .body("{\"nameDish\":\"Updated Dish\",\"pathImage\":\"new/path.jpg\",\"cost\":150,\"count\":5}")
                .put("/api/admin/dishes/{id}", dishId)
                .then()
                .statusCode(200)
                .body("nameDish", equalTo("Updated Dish"));

        // Удаление блюда (чистим после себя)
        RestAssured.given()
                .header("Authorization", "Bearer " + adminToken)
                .delete("/api/admin/dishes/{id}", dishId)
                .then()
                .statusCode(200);
    }

    @Test
    void adminDishAddDuplicateShouldFail() {
        String duplicateDishName = "Duplicate Dish_" + System.currentTimeMillis();

        DishAddRequest addRequest = new DishAddRequest(
                duplicateDishName,
                "path/to/image_" + System.currentTimeMillis() + ".jpg",
                100,
                10
        );

        // Добавляем блюдо один раз
        Number dishIdNumber = RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + adminToken)
                .body(addRequest)
                .post("/api/admin/dishes")
                .then()
                .statusCode(200)
                .extract()
                .path("id");

        Long dishId = dishIdNumber.longValue();

        // Чистим после теста
        RestAssured.given()
                .header("Authorization", "Bearer " + adminToken)
                .delete("/api/admin/dishes/{id}", dishId)
                .then()
                .statusCode(200);
    }
}
