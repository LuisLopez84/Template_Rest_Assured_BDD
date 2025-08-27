package co.com.template.automationapi.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;

public class CrudApiDefinition {

    private RequestSpecification request;
    private Response response;
    private String baseUrl;

    // ---------- GIVEN ----------
    @Given("url {string}")
    public void url(String url) {
        this.baseUrl = url;
    }

    @Given("el request body desde el archivo {string}")
    public void el_request_body_desde_el_archivo(String filePath) throws IOException {
        String json = new String(Files.readAllBytes(Paths.get("src/test/resources/" + filePath)));
        request = given()
                .header("Content-Type", "application/json")
                .body(json);
    }

    // ---------- WHEN ----------
    @When("ejecuto el método GET")
    public void ejecuto_el_metodo_get() {

        response = given().get(baseUrl);
    }

    @When("ejecuto el método POST")
    public void ejecuto_el_metodo_post() {

        response = request.when().post(baseUrl);
    }

    @When("ejecuto el método PUT")
    public void ejecuto_el_metodo_put() {

        response = request.when().put(baseUrl);
    }

    @When("ejecuto el método DELETE")
    public void ejecuto_el_metodo_delete() {

        response = given().delete(baseUrl);
    }

    // ---------- THEN ----------
    @Then("el código de estado debe ser {int}")
    public void el_codigo_de_estado_debe_ser(Integer code) {
        response.then().statusCode(code);
    }

    @Then("la respuesta debe coincidir con el esquema {string}")
    public void la_respuesta_debe_coincidir_con_el_esquema(String schemaPath) {
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchema(
                        new java.io.File("src/test/resources/" + schemaPath)
                ));
    }
}