package StepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginPageStepDefinition {

    public WebDriver driver;

    @Given("user is on login page")
    public void userCheckLoginPageLoad() throws Exception{
        System.setProperty("webdriver.chrome.driver","D:\\My Learnings\\Selenium+Cucumber+Java\\Booking.com_Selenium_Practice\\booking_app_selenium_practice\\src\\main\\java\\Drivers\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.booking.com/");
        Thread.sleep(5000);
        driver.findElement(By.xpath("//body//div[@id='onetrust-consent-sdk']//button[@id='onetrust-accept-btn-handler']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[contains(text(),'Sign in or register')]")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("username")).sendKeys("rishidevkilaru2995@gmail.com");
        
        
    }

    @When("user enter emailaddress and password")
    public void userEnterEmailAddressAndPassword(){

    }

    @Then("user click on login button")
    public void userClickLoginButton(){

    }

    @Then("user should be logged into application successfully")
    public void userLoggedInSuccessfully(){

    }
}
