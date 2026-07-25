package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.GenericActions;

public class LoginPage {

    WebDriver driver;
    GenericActions genericActions;

    @FindBy(xpath = "//body//div[@id='onetrust-consent-sdk']//button[@id='onetrust-accept-btn-handler']")
    WebElement acceptCookies;

    @FindBy(xpath = "//span[contains(text(),'Sign in or register')]")
    WebElement signInOrRegister;

    @FindBy(id = "username")
    WebElement emailAddress;

    @FindBy(xpath = "//span[contains(text(),'Continue with')]")
    WebElement continueWithEmailButton;
     
    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.genericActions = new GenericActions(driver);
        PageFactory.initElements(driver, this); // this is to initialize the @FindBy keyword and find elements in the page and assign them to the webelements
    }

    public void loginPageLoad() throws Exception{
        genericActions.clickAction(acceptCookies);
        genericActions.clickAction(signInOrRegister);
        genericActions.sendKeysAction(emailAddress, "rishidevkilaru2995@gmail.com");
        genericActions.clickAction(continueWithEmailButton);
        Thread.sleep(25000); //This wait is to handle confirm human page and otp enter page. Thesee 2 steps must be done manually     
        System.out.println(genericActions.getTitleAction());
    }

}
