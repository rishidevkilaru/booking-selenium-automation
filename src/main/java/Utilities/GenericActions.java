package Utilities;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GenericActions {
    WebDriver driver;
    private static final Logger log = LogManager.getLogger(GenericActions.class);

    public GenericActions(WebDriver driver){
        this.driver = driver;
    }

    public void visibilityWaitAction(WebElement locator){
        if(locator!=null){
        WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        wait.until(ExpectedConditions.visibilityOf(locator));
        js.executeScript("arguments[0].scrollIntoView(true);", locator);
        }
    }

    public void clickableWaitAction(WebElement locator){
        if(locator!=null){
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            wait.until(ExpectedConditions.elementToBeClickable(locator));
            js.executeScript("arguments[0].scrollIntoView(true);", locator);
        }
    }

    public void sendKeysAction(WebElement locator,String value){
        visibilityWaitAction(locator);
        locator.sendKeys(value);
        log.info(value+" text is entered in the field");
    }

    public void clickAction(WebElement locator, String buttonText){
        visibilityWaitAction(locator);
        clickableWaitAction(locator);
        locator.click();
        log.info(buttonText+" button is clicked");
    }

    public String getTitleAction(WebElement locator){
        visibilityWaitAction(locator);
        return driver.getTitle();
    }

    public String getTextAction(WebElement locator){
        visibilityWaitAction(locator);
        return locator.getText();
    }

    public boolean isDisplayedAction(WebElement locator){
        visibilityWaitAction(locator);
        return locator.isDisplayed();
    }

}
