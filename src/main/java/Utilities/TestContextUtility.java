package Utilities;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestContextUtility {

    public WebDriver driver;
    private Map<String, String> testData = new HashMap<>();
    Properties properties;

    public WebDriver driverSetup() throws Exception{
        String browser = properties().getProperty("browser");
        if(browser.equalsIgnoreCase("Chrome")){
            //System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"\\src\\main\\java\\Drivers\\chromedriver.exe");
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
            return driver;
        }
        else if(browser.equalsIgnoreCase("firefox")){
            //System.setProperty("webdriver.firefox.driver","D:\\My Learnings\\Selenium+Cucumber+Java\\Booking.com_Selenium_Practice\\booking_app_selenium_practice\\src\\main\\java\\Drivers\\geckodriver.exe");
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
            return driver;
        }
        else{
            //System.setProperty("webdriver.ie.driver","D:\\My Learnings\\Selenium+Cucumber+Java\\Booking.com_Selenium_Practice\\booking_app_selenium_practice\\src\\main\\java\\Drivers\\chromedriver.exe");
            WebDriverManager.edgedriver().setup();
            driver = new InternetExplorerDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
            return driver;
        } 
    }

    public Properties properties() throws Exception{
        FileInputStream fis1 = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\configuration.properties");
        this.properties = new Properties();
        properties.load(fis1);
        return properties;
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
