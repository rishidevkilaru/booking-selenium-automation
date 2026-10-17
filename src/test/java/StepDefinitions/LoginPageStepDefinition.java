package StepDefinitions;

import PageObjects.PageObjects;
import Pages.LoginPage;
import Pages.SearchPage;
import Utilities.ExcelReader;
import Utilities.TestContextUtility;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginPageStepDefinition {

    PageObjects pageObjects;
    LoginPage loginPage;
    SearchPage searchPage;
    TestContextUtility testContextUtility;

    public LoginPageStepDefinition(TestContextUtility testContextUtility){
        pageObjects = new PageObjects(testContextUtility);
        this.testContextUtility = testContextUtility;
        this.loginPage = pageObjects.loginPageObject();
        this.searchPage = pageObjects.searchPageObject();

    }

    @Given("user is on login page")
    public void user_is_on_login_page() throws Exception{
        loginPage.loginPageLoad();
    }

    @And("user loads test data for {string} from sheet {string}")
    public void user_loads_test_data_from_sheet(String testCaseId, String sheetName) {
        testContextUtility.setTestData(ExcelReader.getRowData(sheetName, testCaseId));
    }

    @When("user enter emailaddress")
    public void user_enter_emailaddress() throws Exception{
        loginPage.enterEmailAddress(testContextUtility.getData("ToEmailAddress"));
}

    @When("user enter emailaddress as {string}")
    public void user_enter_email_address_as(String emailAddress) throws Exception{
        loginPage.enterEmailAddress(emailAddress);
    }

    @Then("user click on {string} button")
    public void user_click_on_button(String button) throws Exception{
        if(button.equalsIgnoreCase("Continue with Email")){
            loginPage.clickLoginButton();
        }
        else if(button.equalsIgnoreCase("Continue")){
            
        }
        else if(button.equalsIgnoreCase("Search")){
            searchPage.clickSearchButton();
        }
        else{
            System.out.println("Button is not found");
        }
    }

    @Then("user be logged into application successfully")
    public void user_be_logged_into_application_successfully() throws Exception{
        loginPage.titleCheck();
    }

    @When("user click on google login link")
    public void user_click_on_google_login_link() throws Exception{
        //loginPage.clickGoogleLoginLink();
    }

    @Then("user enter {string} and {string} in google login page")
    public void user_enter_email_address_and_password_in_google_login_page(String emailAddress, String password) throws Exception{
        //System.out.println("Email and password are "+emailAddress+", "+password);
        //loginPage.enterEmaillAddressPassword(emailAddress,password);
    }
}
