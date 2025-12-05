package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepdefinitions", "hooks"},
    plugin = {
        "pretty",
        "html:target/complete-reports.html",
        "json:target/cucumber.json"
    },
    monochrome = true,
    tags = "@smoke or @regression or @product or @cart or @checkout"
)
public class CompleteTestRunner {
}