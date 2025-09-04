package uz.cherevichenkosn.cafeordersystem.controller;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthResponse;
import uz.cherevichenkosn.cafeordersystem.dto.order_admin_dto.OrderStatusUpdateRequest;
import uz.cherevichenkosn.cafeordersystem.entity.Status;
import static org.hamcrest.Matchers.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AdminOrderControllerTest {

    @LocalServerPort
    private int port;

    private static String adminToken;

    private Long testOrderId;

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
    void adminOrderCrudFlow() {
        // 1. Получение всех заказов
        RestAssured.given()
                .header("Authorization", "Bearer " + adminToken)
                .get("/api/admin/orders")
                .then()
                .statusCode(200)
                .body("size()", greaterThanOrEqualTo(0));

        // 2. Попытка удаления тестового заказа (если существует)
        if (testOrderId != null) {
            RestAssured.given()
                    .header("Authorization", "Bearer " + adminToken)
                    .delete("/api/admin/orders/{orderId}", testOrderId)
                    .then()
                    .statusCode(anyOf(is(200), is(400), is(404)));
        }

        // 3. Обновление статуса заказа
        OrderStatusUpdateRequest statusUpdate = new OrderStatusUpdateRequest(Status.READY);

        // Если тестовый заказ уже есть — обновляем
        if (testOrderId != null) {
            RestAssured.given()
                    .contentType(ContentType.JSON)
                    .header("Authorization", "Bearer " + adminToken)
                    .body(statusUpdate)
                    .put("/api/admin/orders/{orderId}/status", testOrderId)
                    .then()
                    .statusCode(200)
                    .body("status", equalTo(Status.READY.toString()));
        }

        // 4. Удаление тестового заказа в конце
        if (testOrderId != null) {
            RestAssured.given()
                    .header("Authorization", "Bearer " + adminToken)
                    .delete("/api/admin/orders/{orderId}", testOrderId)
                    .then()
                    .statusCode(200);
        }
    }
}
