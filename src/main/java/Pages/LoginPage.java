package Pages;

import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.GenericActions;

public class LoginPage {

    WebDriver driver;
    GenericActions genericActions;
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.genericActions = new GenericActions(driver);
        PageFactory.initElements(driver, this); // this is to initialize the @FindBy keyword and find elements in the page and assign them to the webelements
    }

    @FindBy(xpath = "//body//div[@id='onetrust-consent-sdk']//button[@id='onetrust-accept-btn-handler']")
    WebElement acceptCookies;

    @FindBy(xpath = "//span[contains(text(),'Sign in or register')]")
    WebElement signInOrRegister;

    @FindBy (xpath = "//div[@class='c1cb99b7ca']//button[@aria-label='Dismiss sign-in info.']")
    WebElement dismissSignInInfo;

    @FindBy(id = "username")
    WebElement emailAddress;

    @FindBy(xpath = "//div[@class='Header_main']//a[@aria-label='Booking.com']")
    WebElement pageTitle;

    @FindBy(xpath = "//span[contains(text(),'Continue with')]")
    WebElement continueWithEmailButton;

    @FindBy(xpath = "//a[@title='Sign in with Google']")
    WebElement googleLoginLink;

    @FindBy(xpath = "//div[contains(text(),'Email or phone')]/preceding-sibling::input")
    WebElement googleEmailAddress;

    @FindBy(xpath = "//div[contains(text(),'Enter your password')]/preceding-sibling::input")
    WebElement googlePassword;

    @FindBy(xpath = "//span[contains(text(),'Next')]")
    WebElement nextButton;

    @FindBy(xpath = "//ul[@class='Dl08I']/li//div[@class='yAlK0b']")
    List<WebElement> googleAccountList;
     
    
    public void loginPageLoad() throws Exception{
        genericActions.clickAction(acceptCookies,acceptCookies.getText());
        genericActions.clickAction(signInOrRegister,signInOrRegister.getText());
        //genericActions.clickAction(dismissSignInInfo);
    }

    public void enterEmailAddress(String emailAddress) throws Exception{
        genericActions.sendKeysAction(this.emailAddress, emailAddress);
        log.info("Email Address is entered");
    }

    public void titleCheck() throws Exception{
        String title = genericActions.getTitleAction(pageTitle);
        log.info("Title of the page is: "+title);
        if(title.contains("Booking.com")){
            log.info("User is logged in successfully");
        }
        else{
            log.info("User is NOT logged in successfully");
        }
    }

    public void clickLoginButton() throws Exception{
        genericActions.clickAction(continueWithEmailButton, continueWithEmailButton.getText());
    }

    // public void clickGoogleLoginLink() throws Exception{
    //     genericActions.clickAction(googleLoginLink);
    //     Thread.sleep(1500);
    // }

    // public void enterEmaillAddressPassword(String emailAddress, String password) throws Exception{
    //     Set<String> windows = driver.getWindowHandles(); //This step is common for both the approches
    //     Iterator<String> iterator = windows.iterator();
    //     String parentWindow = iterator.next();
    //     String childWindow = iterator.next();
    //     driver.switchTo().window(childWindow);
    //     System.out.println("Active Window changed successfully to child window");

    //     // Set<String> windowHandles = driver.getWindowHandles();
    //     // String currentWindow = driver.getWindowHandle();
    //     // for(String window: windowHandles){
    //     //     if(window!=currentWindow){
    //     //         driver.switchTo().window(window);
    //     //         break;
    //     //     }
    //     // }
    //     // If Emailaddresses list is shown
    //     // for(WebElement email: googleAccountList){
    //     //     if(email.getText().equalsIgnoreCase(emailAddress)){
    //     //         genericActions.clickAction(email);
    //     //         break;
    //     //     }
    //     // }

    //     genericActions.sendKeysAction(googleEmailAddress, emailAddress);
    //     genericActions.clickAction(nextButton);
    //     genericActions.sendKeysAction(googlePassword, password);
    //     genericActions.clickAction(nextButton);


    // }

}
