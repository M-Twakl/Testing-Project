package Runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/main/Features",
        glue = "StepDefinition",
        tags = "@Smoke",
        plugin = {
                "pretty",
                "html:target/smoke-reports.html",
                "json:target/smoke.json"
        }
)
public class SmokeTestRunner extends AbstractTestNGCucumberTests {
}
