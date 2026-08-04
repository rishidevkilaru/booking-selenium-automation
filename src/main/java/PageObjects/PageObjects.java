package PageObjects;

import org.openqa.selenium.WebDriver;

import Pages.LoginPage;
import Pages.SearchPage;
import Utilities.TestContextUtility;

public class PageObjects {

    WebDriver driver;
    LoginPage loginPage;
    SearchPage searchPage;

    public PageObjects(TestContextUtility testContextUtility){
        this.driver = testContextUtility.driver;
    }

    public  LoginPage loginPageObject(){
        return loginPage = new LoginPage(driver);
    }

    public SearchPage searchPageObject(){
        return searchPage = new SearchPage(driver);
    }

}
