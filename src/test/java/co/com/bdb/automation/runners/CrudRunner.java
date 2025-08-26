package co.com.bdb.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "co.com.bdb.automation.stepdefinitions",
        plugin = {
                "pretty",
                "summary",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "html:target/cucumber-reports/html-report",
                "json:target/cucumber-reports/cucumber.json"
        },
        monochrome = true
)
public class CrudRunner extends AbstractTestNGCucumberTests {
}