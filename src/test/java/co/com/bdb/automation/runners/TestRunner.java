package co.com.bdb.automation.runners;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"co.com.bdb.automation.stepdefinitions"},
        plugin = {"pretty", "json:target/cucumber-reports/reqres.json", "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
//        tags = "@Regression"
)
public class TestRunner extends AbstractTestNGCucumberTests {

        @Override
        @DataProvider(parallel = true)
        public Object[][] scenarios() {
                return super.scenarios();
        }
}