package ro.qatester.api.tests;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

// Importuri statice pentru a face codul mai citibil (Given, When, Then)
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class SystemHealthTest {

    @BeforeClass
    public void setup() {
        // Setăm URL-ul de bază global pentru acest test
        // Astfel nu trebuie să scriem tot URL-ul la fiecare request
        RestAssured.baseURI = "https://test.hapifyme.com/api";
    }

    @Test
    public void testSystemHealthCheck() {
        // Cheia API preluată din Requests-Responses-HapifyMe.txt
        String apiKey = "b19e75370eeb62aa127b90db355bff149d3f41f6e3e1091fe55969e017cc70e9";

        given()
                .header("Authorization", apiKey) // 1. PREGĂTIRE (GIVEN)
                .log().all() // Opțional: Printează detaliile cererii în consolă pentru debugging
                .when()
                .get("/system/health_check.php") // 2. ACȚIUNE (WHEN)
                .then()
                .log().body() // Opțional: Printează răspunsul în consolă
                .statusCode(200) // 3. VALIDARE (THEN) - Verificăm statusul
                .body("status", equalTo("success")) // Verificăm câmpul 'status' din JSON
                .body("message", equalTo("System health check successful."));
    }

    @Test
    public void testHealthCheckUnauthorized() {
        given()
                // NU punem header-ul de Authorization
                .log().all()
                .when()
                .get("/system/health_check.php")
                .then()
                .log().body()
                // Conform hapifyMe API specs sau comportament standard
                // Ne așteptăm la eroare de acces
                .statusCode(401) // Verificăm că accesul e refuzat
                .body("status", equalTo("error"));
    }
}