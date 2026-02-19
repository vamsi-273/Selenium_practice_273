package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "stepDefinitions",
        tags = "not @ignore",
        plugin = {"pretty", "timeline:target/timeline", "html:target/cucumber-report.html", "json:target/checkout-report.json", "junit:target/cucumber.xml"}
)

public class TestRunner extends AbstractTestNGCucumberTests {
}
