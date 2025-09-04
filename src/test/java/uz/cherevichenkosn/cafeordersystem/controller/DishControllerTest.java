package uz.cherevichenkosn.cafeordersystem.controller;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthResponse;
import uz.cherevichenkosn.cafeordersystem.dto.dish_service_dto.DishResponse;
import java.util.List;
import static org.hamcrest.Matchers.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class DishControllerTest {

    @LocalServerPort
    private int port;

    private static String token;

    @BeforeAll
    void setup() {
        RestAssured.port = port;
        RestAssured.defaultParser = io.restassured.parsing.Parser.JSON;

        // Логинимся существующим пользователем
        var loginResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body("{\"email\":\"11@example.com\",\"password\":\"pass123\"}")
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .as(AuthResponse.class);

        token = loginResponse.token();
    }

    @Test
    void getAllDishes() {
        RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .get("/api/dishes/all")
                .then()
                .statusCode(200)
                .body("$", not(empty())); // Проверяем, что список не пустой
    }

    @Test
    void getDishById() {
        // Берём первый dish из списка
        List<DishResponse> dishes = RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .get("/api/dishes/all")
                .then()
                .statusCode(200)
                .extract().jsonPath().getList(".", DishResponse.class);

        Long dishId = dishes.get(0).id();

        RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .get("/api/dishes/" + dishId)
                .then()
                .statusCode(200)
                .body("id", equalTo(dishId.intValue()));
    }

    @Test
    void getDishByName() {
        // Берём первый dish из списка
        List<DishResponse> dishes = RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .get("/api/dishes/all")
                .then()
                .statusCode(200)
                .extract().jsonPath().getList(".", DishResponse.class);

        String dishName = dishes.get(0).nameDish();

        RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .get("/api/dishes/name/" + dishName)
                .then()
                .statusCode(200)
                .body("nameDish", equalTo(dishName));
    }

}
