package AutomationTest.mission;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",   // adjust path if needed
        glue = {"AutomationTest.mission"},
        tags = "@API",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/api-cucumber.html",
                "json:target/cucumber-reports/api-cucumber.json"
        }
)
public class ApiRunnerTest extends AbstractTestNGCucumberTests {
}
