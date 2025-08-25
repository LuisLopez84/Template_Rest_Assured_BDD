package co.com.bdb.automation.steps;


import co.com.bdb.automation.support.Config;
import co.com.bdb.automation.support.EnvironmentValuesTask;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import co.com.bdb.automation.support.CustomRequestSpecification;

public class GetUsersSteps {

    private Response response;

    @Given("la API está disponible")
    public void la_api_esta_disponible() {
        baseURI = Config.BASE_URL;
    }

    @When("realizo una petición GET a {string}")
    public void realizo_peticion_get(String endpoint) {
        response = given()
                .spec(CustomRequestSpecification.getDefaultSpec())
                .when()
                .get(endpoint);
    }

    @Then("la respuesta debe tener código de estado {int}")
    public void validar_codigo_estado(int statusCode) {
        response.then().statusCode(statusCode);
    }

    @Then("el campo {string} debe contener usuarios")
    public void validar_campo_data(String field) {
        response.then().body(field, not(empty()));
    }
}