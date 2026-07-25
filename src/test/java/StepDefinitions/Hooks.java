package StepDefinitions;

import org.openqa.selenium.WebDriver;
import Utilities.TestContextUtility;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    public WebDriver driver;

    public Hooks(TestContextUtility testContextUtility){
        this.driver = testContextUtility.driverSetup();
    }

    @Before
    public void setUp() throws Exception{
        driver.get("https://www.booking.com/");
        Thread.sleep(5000);
    }

    @After
    public void tearDown(){
        driver.quit();
    }

}
