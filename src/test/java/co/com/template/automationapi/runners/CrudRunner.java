package co.com.template.automationapi.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "co.com.template.automationapi.stepdefinitions",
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