package StepDefinitions;

import org.openqa.selenium.WebDriver;
import Utilities.TestContextUtility;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;

public class Hooks {
    public WebDriver driver;

    public Hooks(TestContextUtility testContextUtility){
        this.driver = testContextUtility.driverSetup();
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
        driver.get("https://www.booking.com/");
        Thread.sleep(2000);
    }

    @After
    public void tearDown(){
       //driver.quit();
    }

}
