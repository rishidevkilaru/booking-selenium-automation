package PageObjects;

import org.openqa.selenium.WebDriver;

import Pages.LoginPage;
import Utilities.TestContextUtility;

public class PageObjects {

    WebDriver driver;
    LoginPage loginPage;

    public PageObjects(TestContextUtility testContextUtility){
        this.driver = testContextUtility.driver;
    }

    public  LoginPage loginPageObject(){
        return loginPage = new LoginPage(driver);
    
    }

}
