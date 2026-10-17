package Utilities;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestContextUtility {

    public WebDriver driver;
    private Map<String, String> testData = new HashMap<>();

    public WebDriver driverSetup(){
        System.setProperty("webdriver.chrome.driver","D:\\My Learnings\\Selenium+Cucumber+Java\\Booking.com_Selenium_Practice\\booking_app_selenium_practice\\src\\main\\java\\Drivers\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        return driver;
    }

    //Below 3 methods are to GET and SET the test data from the excel.
    public void setTestData(Map<String, String> testData) {
    this.testData = testData;
    }

    public Map<String, String> getTestData() {
        return testData;
    }

    public String getData(String column) {
        return testData.get(column);
    }

}
