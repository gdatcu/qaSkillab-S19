package ro.qatester.api.tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;

public class RevokeApiKeyTest {
    @Test
    public void testRevokeApiKey() {
        // În practică, acest key ar veni dintr-o metodă de register
        // Aici folosim un placeholder sau unul generat manual pentru demo
        String userApiKey = "d38f6940bc82bab42420a931ff05041ed10d30420e18a9481cee32193ae54249";

        given()
                .baseUri("https://test.hapifyme.com/api")
                .header("Authorization", userApiKey) // Autentificare cu API Key
                .contentType(ContentType.JSON)
                .when()
                .post("/user/revoke_api_key.php")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", equalTo("API key has been successfully revoked."));
    }

}
