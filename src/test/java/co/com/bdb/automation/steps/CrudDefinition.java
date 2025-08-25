package co.com.bdb.automation.steps;

import co.com.bdb.automation.basetesturl.User;
import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

public class CrudDefinition {

    private Response response;
    private User user;

    @Given("la API de ReqRes está disponible")
    public void laApiDeReqResEstaDisponible() {
        RestAssured.baseURI = "https://reqres.in/api";
    }

    @When("consulto la lista de usuarios en la página {int}")
    public void consultoListaUsuarios(int page) {
        response = given()
                .when()
                .get("/users?page=" + page);
    }

    @Then("la respuesta debe contener usuarios")
    public void laRespuestaDebeContenerUsuarios() {
        response.then().statusCode(200);
        Assert.assertTrue(response.jsonPath().getList("data").size() > 0);
    }

    @When("creo un usuario con nombre {string} y trabajo {string}")
    public void creoUnUsuario(String name, String job) {
        user = new User(name, job);
        response = given()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("/users");
    }

    @Then("el usuario debe ser creado exitosamente")
    public void usuarioCreadoExitosamente() {
        response.then().statusCode(201);
        Assert.assertEquals(response.jsonPath().getString("name"), user.getName());
    }

    @When("actualizo el usuario con id {string} con nombre {string} y trabajo {string}")
    public void actualizoUsuarioPut(String id, String name, String job) {
        user = new User(name, job);
        response = given()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .put("/users/" + id);
    }

    @Then("la respuesta debe reflejar el cambio con PUT")
    public void respuestaConPut() {
        response.then().statusCode(200);
        Assert.assertEquals(response.jsonPath().getString("job"), user.getJob());
    }

    @When("modifico parcialmente el usuario con id {string} con nombre {string} y trabajo {string}")
    public void modificoUsuarioPatch(String id, String name, String job) {
        user = new User(name, job);
        response = given()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .patch("/users/" + id);
    }

    @Then("la respuesta debe reflejar el cambio con PATCH")
    public void respuestaConPatch() {
        response.then().statusCode(200);
        Assert.assertEquals(response.jsonPath().getString("job"), user.getJob());
    }

    @When("elimino el usuario con id {string}")
    public void eliminoUsuario(String id) {
        response = given()
                .when()
                .delete("/users/" + id);
    }

    @Then("la respuesta debe ser exitosa con status {int}")
    public void respuestaDeleteExitosa(int status) {
        response.then().statusCode(status);
    }
}
