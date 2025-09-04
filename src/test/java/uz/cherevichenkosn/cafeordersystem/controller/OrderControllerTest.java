package uz.cherevichenkosn.cafeordersystem.controller;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthResponse;
import uz.cherevichenkosn.cafeordersystem.dto.order_service_dto.OrderCreateRequest;
import uz.cherevichenkosn.cafeordersystem.dto.order_service_dto.OrderAddDishRequest;
import uz.cherevichenkosn.cafeordersystem.dto.order_service_dto.OrderRemoveDishRequest;
import static org.hamcrest.Matchers.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class OrderControllerTest {

    @LocalServerPort
    private int port;

    private String token;

    private Long testOrderId;

    @BeforeAll
    void setup() {
        RestAssured.port = port;
        RestAssured.defaultParser = io.restassured.parsing.Parser.JSON;

        // Логин пользователя
        AuthResponse loginResponse = RestAssured.given()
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
    void orderCrudFlow() {
        // 1. Получаем все свои заказы
        RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .get("/api/orders/my")
                .then()
                .statusCode(200);

        // 2. Создание нового заказа (без проверки dishes.size())
        OrderCreateRequest createRequest = new OrderCreateRequest();
        Number idNumber = RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .body(createRequest)
                .post("/api/orders/create")
                .then()
                .statusCode(200)
                .extract()
                .path("id");

        testOrderId = idNumber.longValue();

        // 3. Добавляем блюдо в заказ
        OrderAddDishRequest addDishRequest = new OrderAddDishRequest(testOrderId, 8L, 1);
        RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .body(addDishRequest)
                .post("/api/orders/add-dish")
                .then()
                .statusCode(200)
                .body("dishes.find { it.id == 8 }", notNullValue());

        // 4. Удаляем блюдо из заказа
        OrderRemoveDishRequest removeDishRequest = new OrderRemoveDishRequest(testOrderId, 8L);
        RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .body(removeDishRequest)
                .post("/api/orders/remove-dish")
                .then()
                .statusCode(200)
                .body("dishes.find { it.id == 8 }", nullValue());

        // 5. Получаем свои заказы
        RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .get("/api/orders/my")
                .then()
                .statusCode(200);

        // 6. Удаляем заказ в конце
        RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .delete("/api/orders/{id}", testOrderId)
                .then()
                .statusCode(204);
    }
}
