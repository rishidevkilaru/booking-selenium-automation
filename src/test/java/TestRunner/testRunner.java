package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/Featurefiles/login_page.feature",
    glue = "StepDefinitions",
    monochrome = true,
    tags = "@ContinueWithGoogleLogin",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber-pretty.html",
        "json:target/cucumber-reports/CucumberTestReport.json"
    }
)

public class TestRunner extends AbstractTestNGCucumberTests{
    // mvn test -Dtest=TestRunner
    // mvn -Dmaven.surefire.debug test -Dtest=TestRunner - DEBUG mode
}

