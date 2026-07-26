package Utilities;

import java.time.Duration;

import org.openqa.selenium.By;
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

    public void waitAction(WebElement locator){
        if(locator!=null){
        WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(locator));
        }
    }

    public void sendKeysAction(WebElement locator,String value){
        waitAction(locator);
        locator.sendKeys(value);
    }

    public void clickAction(WebElement locator){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", locator);
        waitAction(locator);
        locator.click();
    }

    public String getTitleAction(){
        return driver.getTitle();
    }

}
