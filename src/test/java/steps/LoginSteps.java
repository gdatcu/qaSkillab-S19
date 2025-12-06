package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ro.qatester.api.models.LoginRequest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

public class LoginSteps {

    private RequestSpecification request;
    private Response response;

    @Given("I define the base URL as {string}")
    public void setBaseUrl(String url) {
        request = given().baseUri(url).contentType("application/json");
    }

    @Given("I prepare a login request for user {string} with password {string}")
    public void prepareLoginBody(String user, String pass) {
        LoginRequest loginBody = new LoginRequest(user, pass);
        request.body(loginBody);
    }

    @When("I send a POST request to {string}")
    public void sendPostRequest(String endpoint) {
        response = request.when().post(endpoint);
    }

    @Then("I receive a {int} status code")
    public void verifyStatusCode(int code) {
        response.then().statusCode(code);
    }

    @Then("I receive a successful login message")
    public void verifyLoginMessage() {
        response.then().body("message", is("Login successful"));
    }
}
