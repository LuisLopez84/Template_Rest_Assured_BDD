package co.com.bdb.automation.stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

public class CrudDefinition {

    private Response response;
    private RequestSpecification request;  // <--- FALTA ESTO

    @Given("request body from file {string}")
    public void requestBodyFromFile(String filePath) throws IOException {
        String json = new String(Files.readAllBytes(Paths.get("src/test/resources/" + filePath)));
        request = given()
                .header("Content-Type", "application/json")
                .body(json);
    }

    @When("consulto los usuarios")
    public void consultoLosUsuarios() {
        response = request.when().get("https://fakestoreapi.com/products");
    }
}

    // ---------------- GET ----------------
    @When("consulto los usuarios")
    public void consultoLosUsuarios() {
        response = given()
                .when()
                .get("/users?page=1");
    }

    // ---------------- POST ----------------
    @When("creo un usuario")
    public void creoUnUsuario() throws Exception {
        // leer JSON de datos
        String body = new String(Files.readAllBytes(Paths.get("src/test/resources/data/usersData.json")));
        JSONObject data = new JSONObject(body).getJSONObject("newUser");

        response = given()
                .contentType(ContentType.JSON)
                .body(data.toString())
                .when()
                .post("/users");
    }

    // ---------------- PUT ----------------
    @When("actualizo un usuario con PUT")
    public void actualizoUsuarioPut() throws Exception {
        String body = new String(Files.readAllBytes(Paths.get("src/test/resources/data/usersData.json")));
        JSONObject data = new JSONObject(body).getJSONObject("updateUser");

        response = given()
                .contentType(ContentType.JSON)
                .body(data.toString())
                .when()
                .put("/users/2");
    }

    // ---------------- PATCH ----------------
    @When("actualizo un usuario con PATCH")
    public void actualizoUsuarioPatch() throws Exception {
        String body = new String(Files.readAllBytes(Paths.get("src/test/resources/data/usersData.json")));
        JSONObject data = new JSONObject(body).getJSONObject("updateUser");

        response = given()
                .contentType(ContentType.JSON)
                .body(data.toString())
                .when()
                .patch("/users/2");
    }

    // ---------------- DELETE ----------------
    @When("elimino un usuario")
    public void eliminoUsuario() {
        response = given()
                .when()
                .delete("/users/2");
    }

    // ---------------- VALIDACIONES GENERICAS ----------------
    @Then("la respuesta tiene status {int}")
    public void laRespuestaTieneStatus(int status) {
        response.then().statusCode(status);
    }

    @Then("la respuesta cumple con el esquema {string}")
    public void laRespuestaCumpleConSchema(String schemaPath) {
        response.then().assertThat()
                .body(matchesJsonSchemaInClasspath(schemaPath));
    }
}