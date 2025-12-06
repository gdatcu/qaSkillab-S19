package ro.qatester.api.tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import ro.qatester.api.models.LoginRequest;
import ro.qatester.api.models.LoginResponse;

import static io.restassured.RestAssured.given;

public class Chapter3Exercises {
    @Test
    public void simpleExtraction() {
        String body = "{\"username\": \"test_qa\", \"password\": \"qazXSW@13\"}";

        Response res = given()
                .baseUri("https://test.hapifyme.com/api")
                .contentType("application/json")
                .body(body)
                .when()
                .post("/user/login.php")
                .then()
                .statusCode(200)
                .extract().response();

        String token = res.path("token");
        System.out.println("Token: " + token);
    }

    @Test
    public void professionalTest() {
        // Presupunem clasele POJO definite mai sus
        LoginRequest req = new LoginRequest("test_qa", "qazXSW@13");

        LoginResponse response = given()
                .baseUri("https://test.hapifyme.com/api/user")
                .log().all()
                .contentType("application/json")
                .body(req)
                .when()
                .post("/login.php")
                .as(LoginResponse.class); // Deserializare directă

        if (response.getUser() != null && response.getMessage().contains("successful")) {
            System.out.println("Test POJO Passed! Token length: " + response.getToken().length());
        } else {
            throw new AssertionError("Validarea POJO a eșuat");
        }
    }

}
