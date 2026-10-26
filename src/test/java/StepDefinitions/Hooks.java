package StepDefinitions;

import java.util.Properties;
import org.openqa.selenium.WebDriver;
import Utilities.TestContextUtility;
import io.cucumber.java.After;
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

    @After
    public void tearDown(){
       //driver.quit();
    }

}
