package Pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Utilities.GenericActions;

public class RoomSelectionPage {

    WebDriver driver;
    GenericActions genericActions;

    public RoomSelectionPage(WebDriver driver) {
        this.driver = driver;
        this.genericActions = new GenericActions(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath ="//h3[contains(text(),'Recommended for')]")
    WebElement recommendedRoomsSection;

    @FindBy(xpath ="//a[span[contains(text(),'Reserve your selection')]]")
    WebElement reserveYourSelectionButton;

    @FindBy(xpath ="//button[span[contains(text(),'reserve')]]")
    WebElement reserveButton;

    @FindBy(id ="user-details-heading")
    WebElement bookingDetailsPageTitle;

    @FindBy(xpath ="//td[@class='roomName']//span[@class='hprt-roomtype-icon-link ']")
    List<WebElement> roomTypeList;

    @FindBy(xpath ="//td[@class='roomName']//span[@class='bui-f-font-featured']")
    List<WebElement> roomsCountList;

    public void recommendedRoomsDisplayed() {
        if(recommendedRoomsSection.isDisplayed()){
            System.out.println("Recommended rooms section is displayed.");
            for(int i=0; i<roomTypeList.size(); i++){
                String count = roomsCountList.get(i).getText();
                System.out.println("Recommended Room Type: " + roomTypeList.get(i).getText() + " (Count: " + count.substring(0,count.length()-2) + ")");
            }
        }
    }

    public void clickReserveYourSelectionButton() {
        genericActions.clickAction(reserveYourSelectionButton);
    }

    public void clickReserveButton() {
        genericActions.clickAction(reserveButton);
    }

    public void navigateToBookingDetailsPage() {
        if(genericActions.isDisplayedAction(bookingDetailsPageTitle)){
            System.out.println("Booking details page loaded successfully.");
        }
    }
}
