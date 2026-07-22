package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/Featurefiles/login_page.feature",
    glue = "StepDefinitions",
    monochrome = true,
    tags = ""
)

public class testRunner extends AbstractTestNGCucumberTests{
    //mvn test -Dtest=testRunner
    //mvn -Dmaven.surefire.debug test -Dtest=testRunner - DEBUG mode
}

