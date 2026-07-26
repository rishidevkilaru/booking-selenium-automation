package StepDefinitions;

import org.openqa.selenium.WebDriver;

import PageObjects.PageObjects;
import Pages.LoginPage;
import Utilities.GenericActions;
import Utilities.TestContextUtility;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginPageStepDefinition {

    WebDriver driver;
    PageObjects pageObjects;
    LoginPage loginPage;
    GenericActions genericActions;

    public LoginPageStepDefinition(TestContextUtility testContextUtility){
        this.driver = testContextUtility.driver;
        pageObjects = new PageObjects(testContextUtility);
        this.loginPage = pageObjects.loginPageObject();

    }

    @Given("user is on login page")
    public void userCheckLoginPageLoad() throws Exception{
        loginPage.loginPageLoad();
    }

    @When("user enter emailaddress as {string}")
    public void userEnterEmailAddressAndPassword(String emailAddress) throws Exception{
        loginPage.enterEmailAddress(emailAddress);
    }

    @Then("user click on {string} button")
    public void userClickButton(String button) throws Exception{
        if(button.equalsIgnoreCase("Continue with email")){
            loginPage.clickLoginButton();
        }
        else if(button.equalsIgnoreCase("Continue")){
            loginPage.clickContinueButton();
        }
        else{
            System.out.println("Button is not found");
        }
    }

    @Then("user be logged into application successfully")
    public void userLoggedInSuccessfully() throws Exception{
        loginPage.titleCheck();
    }

    @When("user click on google login link")
    public void userClickOnGoogleLoginLink() throws Exception{
        loginPage.clickGoogleLoginLink();
    }

    @Then("user enter {string} and {string} in google login page")
    public void userSelectTheGoogleAccount(String emailAddress, String password) throws Exception{
        System.out.println("Email and password are "+emailAddress+", "+password);
        loginPage.enterEmaillAddressPassword(emailAddress,password);
    }
}
