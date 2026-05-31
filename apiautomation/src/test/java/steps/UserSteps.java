package steps;
import endpoints.Endpoints;
import models.User;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import io.cucumber.java.en.*;

public class UserSteps {

	private Response response;

    @Given("I create a user with name {string} and job {string}")
    public void createUser(String name, String job) {
        User user = new User(name, job);
        response = given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(Endpoints.CREATE_USER);
    }

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int statusCode) {
        assertEquals(response.getStatusCode(), statusCode);
    }

    @Then("the response should contain the name {string}")
    public void verifyResponseContainsName(String name) {
        assertTrue(response.getBody().asString().contains(name));
    }
}
