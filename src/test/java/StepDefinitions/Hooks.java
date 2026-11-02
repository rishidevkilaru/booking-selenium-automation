package StepDefinitions;

import java.io.File;
import java.util.Properties;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.Scenario;
import Utilities.TestContextUtility;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;

public class Hooks {
    public WebDriver driver;
    Properties properties;

    public Hooks(TestContextUtility testContextUtility) throws Exception{
        this.driver = testContextUtility.driverSetup();
        this.properties = testContextUtility.properties();
    }

    // @AfterStep
    // public void slowDown() throws InterruptedException {
    //     long delay = Long.getLong("stepDelayMs", 0);
    //     if (delay > 0) {
    //         Thread.sleep(delay);
    //     }
    // }

    @Before
    public void setUp() throws Exception{
        String environment = properties.getProperty("env");
        if(environment.equalsIgnoreCase("Prod")){
            driver.get("https://www.booking.com/");
            Thread.sleep(1500);
        }
    }

    @AfterStep
    public void addScreenshot(Scenario scenario) throws Exception{
        if(scenario.isFailed()){
            File screenshotPath = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            byte[] screenshotFile = FileUtils.readFileToByteArray(screenshotPath);
            scenario.attach(screenshotFile, "image/png", "FailureScreenshot");
            //Once the screenshot is attached to the scenario, the extentreport automatically identifies the screenshot and pulls out from this to add in th report
        }
    }

    @After
    public void tearDown(){
       //driver.quit();
    }

}
