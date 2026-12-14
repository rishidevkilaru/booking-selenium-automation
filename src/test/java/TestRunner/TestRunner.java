package TestRunner;

import org.testng.annotations.DataProvider;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/FeatureFiles/room_selection.feature",
    glue = "StepDefinitions",
    monochrome = true,
    tags = "",
    plugin = {
        "pretty",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
        "rerun:test-output-failed/failedScenarios.txt"
        //"html:target/cucumber-reports/cucumber-pretty.html",
        //"json:target/cucumber-reports/CucumberTestReport.json",
    }
)

public class TestRunner extends AbstractTestNGCucumberTests{

    //this is the only method needed to run the tests in parallel if we have multiple testcases
    @DataProvider(parallel = true) //this boolean value will make sure if tests are to be run in parallel or not 
    public Object[][] scenariosRun(){
        return super.scenarios();
    }

    // mvn clean test -Dtest=TestRunner   -- This will run the test with the default configuration
    // mvn clean test -Dtest=TestRunner "-Dmaven.surefire.debug"     -- This will run the test in debug mode and you can attach the debugger to the process
    // netstat -ano | findstr :5005
    // taskkill /PID 5864 /F
    // mvn test -Dtest=TestRunner -DstepDelayMs=3000     -- This will add a delay of 3000 milliseconds after each step execution
}

