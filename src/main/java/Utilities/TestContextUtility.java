package Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestContextUtility {

    public WebDriver driver;

    public WebDriver driverSetup(){
        System.setProperty("webdriver.chrome.driver","D:\\My Learnings\\Selenium+Cucumber+Java\\Booking.com_Selenium_Practice\\booking_app_selenium_practice\\src\\main\\java\\Drivers\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        return driver;
    }

}
