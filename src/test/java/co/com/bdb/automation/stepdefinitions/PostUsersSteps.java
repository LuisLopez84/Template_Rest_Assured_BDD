package co.com.bdb.automation.stepdefinitions;

import io.cucumber.java.en.When;
import io.restassured.response.Response;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;

public class PostUsersSteps {

    private Response response;

    @When("realizo una petición POST a {string} con el archivo {string}")
    public void realizo_post_con_json(String endpoint, String fileName) throws Exception {
        String jsonBody = new String(Files.readAllBytes(
                Paths.get("src/test/resources/data/" + fileName)));

        response = given()
                .header("Content-Type", "application/json")
                .body(jsonBody)
                .when()
                .post(endpoint);
    }
}