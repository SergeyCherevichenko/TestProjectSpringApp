package uz.cherevichenkosn.cafeordersystem.controller;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import uz.cherevichenkosn.cafeordersystem.dto.auth_client_dto.AuthResponse;
import static org.hamcrest.Matchers.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AdminClientControllerTest {

    @LocalServerPort
    private int port;

    private static String adminToken;

    @BeforeAll
    void setup() {
        RestAssured.port = port;
        RestAssured.defaultParser = io.restassured.parsing.Parser.JSON;


        // Логин админа и получение токена
        var loginResponse = RestAssured.given()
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
    void adminCrudFlow() {
        // 1. Добавление клиента
        var addResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + adminToken)
                .body("{\"name\":\"Test User\",\"phoneNumber\":\"lki\",\"email\":\"t@example.com\",\"password\":\"pass123\"}")
                .post("/api/admin/clients")
                .then()
                .statusCode(200)
                .body("name", equalTo("Test User"))
                .extract()
                .path("id");

        // 2. Получение клиента по ID
        RestAssured.given()
                .header("Authorization", "Bearer " + adminToken)
                .get("/api/admin/clients/{id}", addResponse)
                .then()
                .statusCode(200)
                .body("id", equalTo(addResponse))
                .body("name", equalTo("Test User"));

        // 3. Обновление клиента
        RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + adminToken)
                .body("{\"name\":\"Updated User\",\"phoneNumber\":\"0987654321\",\"email\":\"updatedadmin@example.com\",\"password\":null}")
                .put("/api/admin/clients/{id}", addResponse)
                .then()
                .statusCode(200)
                .body("name", equalTo("Updated User"));

        // 4. Удаление клиента
        RestAssured.given()
                .header("Authorization", "Bearer " + adminToken)
                .delete("/api/admin/clients/{id}", addResponse)
                .then()
                .statusCode(200);

        // 5. Проверка доступа без токена
        RestAssured.given()
                .contentType(ContentType.JSON)
                .body("{\"name\":\"Test User\",\"phoneNumber\":\"1234567890\",\"email\":\"fail@example.com\",\"password\":\"pass123\"}")
                .post("/api/admin/clients")
                .then()
                .statusCode(403);
    }
}
