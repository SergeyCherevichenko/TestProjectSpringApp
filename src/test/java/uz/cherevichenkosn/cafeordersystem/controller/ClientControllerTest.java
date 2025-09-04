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
public class ClientControllerTest {

    @LocalServerPort
    private int port;

    private static String token;

    @BeforeAll
    void setup() {
        RestAssured.port = port;
        RestAssured.defaultParser = io.restassured.parsing.Parser.JSON;
    }


    @Test
    void registerLoginUpdateFlow() {

        // 1. Регистрация
        RestAssured.given()
                .contentType(ContentType.JSON)
                .body("{\"name\":\"Test\",\"phoneNumber\":\"12345678901\",\"email\":\"11@example.com\",\"password\":\"pass123\"}")
                .post("/auth/add")
                .then()
                .statusCode(403);

        // 2. Логин
        var loginResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body("{\"email\":\"11@example.com\",\"password\":\"pass123\"}")
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .as(AuthResponse.class);

        token = loginResponse.token();

        // 3. Update с токеном
        RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .body("{\"name\":\"Updated Test\",\"phoneNumber\":\"12345678901\",\"email\":\"11@example.com\",\"password\":\"pass123\"}")
                .put("/api/clients/me")
                .then()
                .statusCode(200)
                .body("name", equalTo("Updated Test"));
        RestAssured.reset();
        RestAssured.port = port;

        RestAssured.given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer 123") // фиктивный токен
                .body("{\"name\":\"Updated Test\",\"phoneNumber\":\"987654321011\",\"email\":\"test11@example.com\",\"password\":\"pass123\"}")
                .put("/api/clients/me")
                .then()
                .statusCode(403);

    }
}
