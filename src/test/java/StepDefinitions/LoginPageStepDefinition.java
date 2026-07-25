package StepDefinitions;

import org.openqa.selenium.WebDriver;

import PageObjects.PageObjects;
import Pages.LoginPage;
import Utilities.TestContextUtility;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginPageStepDefinition {

    WebDriver driver;
    PageObjects pageObjects;
    LoginPage loginPage;

    public LoginPageStepDefinition(TestContextUtility testContextUtility){
        this.driver = testContextUtility.driver;
        pageObjects = new PageObjects(testContextUtility);
        this.loginPage = pageObjects.loginPageObject();
    }

    @Given("user is on login page")
    public void userCheckLoginPageLoad() throws Exception{
        loginPage.loginPageLoad();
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
