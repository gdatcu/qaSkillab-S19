package ro.qatester.api.tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import ro.qatester.api.models.RegisterRequest;
import ro.qatester.api.models.RegisterResponse;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class HapifyMeRegisterTest {

    @Test
    public void testRegisterWithTimestamp() {
        // 1. Generăm un email unic pentru a evita eroarea "Duplicate entry"
        String uniqueEmail = "john" + System.currentTimeMillis() + "@hapifyme.com";
        String password = "Pass1234!";

        // 2. Pregătim datele (POJO Request)
        RegisterRequest registerBody = new RegisterRequest("John", "Doe", uniqueEmail, password);

        System.out.println("Se încearcă înregistrarea userului: " + uniqueEmail);

        // 3. Trimitem cererea POST
        RegisterResponse response = given()
                .baseUri("https://test.hapifyme.com/api/")
                .contentType(ContentType.JSON)
                .body(registerBody) // Jackson serializaeză automat în JSON cu snake_case
                .log().all()        // Vedem requestul in consolă
                .when()
                .post("user/register.php")
                .then()
                .log().all()        // Vedem răspunsul în consolă
                .statusCode(201)
                .extract()
                .as(RegisterResponse.class); // Deserializare în noul POJO

        // 4. Validăm răspunsul
        // Verificăm statusul și existența ID-ului generat
        assertThat(response.getStatus(), is("success"));
        assertThat(response.getUserId(), not(emptyString()));
        assertThat(response.getMessage(), containsString("successfully"));

        System.out.println("User creat cu ID: " + response.getUserId());
    }
}