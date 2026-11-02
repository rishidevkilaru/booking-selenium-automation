package TestRunner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "@test-output-failed/Screenshots/failedScenarios.txt",
    glue = "StepDefinitions",
    monochrome = true,
    plugin = {
        "pretty",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    }
)

public class RerunTestRunner extends AbstractTestNGCucumberTests{

    //this is the only method needed to run the tests in parallel if we have multiple testcases
    @DataProvider(parallel = true) //this boolean value will make sure if tests are to be run in parallel or not 
    public Object[][] scenariosRun(){
        return super.scenarios();
    }

    // mvn clean test -Dtest=RerunTestRunner   -- This will run the RerunTestRunner class
}

