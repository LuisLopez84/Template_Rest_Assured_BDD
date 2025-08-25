package co.com.bdb.automation.basetesturl;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class UrlBaseTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in/api";
    }
}