package Utilities;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GenericActions {
    WebDriver driver;

    public GenericActions(WebDriver driver){
        this.driver = driver;
    }

    public void visibilityWaitAction(WebElement locator){
        if(locator!=null){
        WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", locator);
        wait.until(ExpectedConditions.visibilityOf(locator));
        }
    }

    public void sendKeysAction(WebElement locator,String value){
        visibilityWaitAction(locator);
        locator.click();
        locator.clear();
        locator.sendKeys(value);
    }

    public void clickAction(WebElement locator){
        visibilityWaitAction(locator);
        locator.click();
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
