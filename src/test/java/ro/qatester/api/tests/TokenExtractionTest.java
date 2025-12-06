package ro.qatester.api.tests;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class TokenExtractionTest {
    // API Key din documentație
    String apiKey = "d38f6940bc82bab42420a931ff05041ed10d30420e18a9481cee32193ae54249";
    String testEmail = "user_1765041104643@example.com"; // Asigură-te că userul există sau folosește date valide

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://test.hapifyme.com/api";
    }

    @Test
    public void testRetrieveAndValidateToken() {
        Response response = given()
                .header("Authorization", apiKey)
                .queryParam("username_or_email", testEmail)
                .log().uri() // Vedem URL-ul generat în consolă
                .when()
                .get("/user/retrieve_token.php");

        // Afișăm răspunsul pentru debug
        response.then().log().body();

        // 1. Validare status HTTP
        response.then().statusCode(200);

        // 2. Extragere date
        JsonPath json = response.jsonPath();
        String status = json.getString("status");
        String confToken = json.getString("confirmation_token");

        System.out.println("Status: " + status);
        System.out.println("Confirmation Token: " + confToken);

        // 3. Validare logică
        Assert.assertEquals(status, "success", "Statusul ar trebui să fie 'success'");

        // AI Tip: Poți întreba ChatGPT "How to assert a string is not null or empty in TestNG?"
        Assert.assertNotNull(confToken, "Token-ul nu trebuie să fie null!");
        Assert.assertFalse(confToken.isEmpty(), "Token-ul nu trebuie să fie gol!");
    }

}