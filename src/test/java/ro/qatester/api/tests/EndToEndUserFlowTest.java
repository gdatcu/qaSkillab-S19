package ro.qatester.api.tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import ro.qatester.api.models.*;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class EndToEndUserFlowTest {

    @Test
    public void testFullUserLifecycle() {
        String baseUri = "https://test.hapifyme.com/api";

        // --- ETAPA 1: REGISTER (Obținem API Key și User ID) ---
        String uniqueEmail = "chain_" + System.currentTimeMillis() + "@hapifyme.com";
        String password = "Pass1234!";
        String firstName = "Chain";
        String lastName = "User";

        RegisterRequest registerBody = new RegisterRequest(firstName, lastName, uniqueEmail, password);

        RegisterResponse registerResponse = given()
                .baseUri(baseUri)
                .contentType(ContentType.JSON)
                .body(registerBody)
                .when()
                .post("/user/register.php")
                .then()
                .statusCode(201) // sau 200 depinde de API
                .extract().as(RegisterResponse.class);

        String extractedApiKey = registerResponse.getApiKey();
        int extractedUserId = Integer.parseInt(registerResponse.getUserId());
        String extractedUsername = registerResponse.getUsername();

        System.out.println("1. Register Done. API Key: " + extractedApiKey + " . Username is: " + extractedUsername);

        // --- ETAPA 2: LOGIN (Obținem Bearer Token) ---
        // Avem nevoie de token pentru ștergere mai târziu
        // Note: HapifyMe login foloseste 'username' care e generat la register, sau email.
        // Presupunem login cu username-ul primit in response-ul de register sau email.

        LoginRequest loginBody = new LoginRequest(extractedUsername, password); // SAU folosim username din registerResponse

        LoginResponse loginResponse = given()
                .baseUri(baseUri)
                .contentType(ContentType.JSON)
                .body(loginBody)
                .when()
                .post("/user/login.php")
                .then()
                .statusCode(200)
                .extract().as(LoginResponse.class);

        String bearerToken = loginResponse.getToken();
        System.out.println("2. Login Done. Bearer Token: " + bearerToken);

        // --- ETAPA 3: UPDATE PROFILE (Folosind API Key) ---
        UpdateProfileRequest updateBody = new UpdateProfileRequest(extractedUserId, "UpdatedName",
                "UpdatedLast", "updated@updated.com", "updated.jpg");

        given()
                .baseUri(baseUri)
                .header("Authorization", extractedApiKey) // Folosim API Key
                .contentType(ContentType.JSON)
                .log().all()
                .body(updateBody)
                .when()
                .put("/user/update_profile.php")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", containsString("updated"));

        System.out.println("3. Update Done.");

        // --- ETAPA 4: DELETE PROFILE (Cleanup - Folosind Bearer Token) ---
        given()
                .baseUri(baseUri)
                .header("Authorization", "Bearer " + bearerToken) // Folosim Bearer Token
                .contentType(ContentType.JSON)
                .when()
                .delete("/user/delete_profile.php")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", containsString("deleted"));

        System.out.println("4. Delete Done. User cleaned up.");
    }
}
