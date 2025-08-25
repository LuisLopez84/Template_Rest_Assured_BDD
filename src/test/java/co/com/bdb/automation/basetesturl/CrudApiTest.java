package co.com.bdb.automation.basetesturl;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CrudApiTest extends UrlBaseTest {

    @Test
    public void testGetUsers() {
        Response response = given()
                .when()
                .get("/users?page=2")
                .then()
                .statusCode(200)
                .extract().response();

        Assert.assertTrue(response.jsonPath().getList("data").size() > 0);
    }

    @Test
    public void testCreateUser() {
        User user = new User("Luis", "QA Engineer");

        Response response = given()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .extract().response();

        Assert.assertEquals(response.jsonPath().getString("name"), "Luis");
    }

    @Test
    public void testUpdateUserPut() {
        User user = new User("Luis", "Senior QA");

        Response response = given()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .put("/users/2")
                .then()
                .statusCode(200)
                .extract().response();

        Assert.assertEquals(response.jsonPath().getString("job"), "Senior QA");
    }

    @Test
    public void testUpdateUserPatch() {
        User user = new User("Luis", "Lead QA");

        Response response = given()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .patch("/users/2")
                .then()
                .statusCode(200)
                .extract().response();

        Assert.assertEquals(response.jsonPath().getString("job"), "Lead QA");
    }

    @Test
    public void testDeleteUser() {
        given()
                .when()
                .delete("/users/2")
                .then()
                .statusCode(204);
    }
}