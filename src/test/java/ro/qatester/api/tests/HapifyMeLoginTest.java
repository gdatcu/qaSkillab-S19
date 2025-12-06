package ro.qatester.api.tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import ro.qatester.api.models.LoginRequest;
import ro.qatester.api.models.LoginResponse;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class HapifyMeLoginTest {

    @Test
    public void testLoginWithPOJO() {
        // 1. Pregătim datele (Obiect Java)
        LoginRequest loginBody = new LoginRequest("test_qa", "qazXSW@13");

        // 2. Trimitem cererea
        LoginResponse response = given()
                .baseUri("https://test.hapifyme.com/api")
                .contentType(ContentType.JSON) // Specificăm că trimitem JSON
                .body(loginBody) // REST Assured face SERIALIZAREA automat
                .when()
                .post("/user/login.php")
                .then()
                .statusCode(200)
                .extract()
                .as(LoginResponse.class); // REST Assured face DESERIALIZAREA automat

        // 3. Validăm datele (folosind obiectul Java primit)
        System.out.println("Token extras: " + response.getToken());

        assertThat(response.getStatus(), is("success"));
        assertThat(response.getToken(), not(emptyString()));
        assertThat(response.getUser().getEmail(), equalTo("test_qa@hapifyme.com"));
    }
}