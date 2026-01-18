package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "features",        // path to your .feature files
        glue = {"stepDefinitions","api.stepDefinitions"},                      // package for your step definitions
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber.json"
        },
        monochrome = true,
        publish = true
)

public class TestRunner extends AbstractTestNGCucumberTests {
}
