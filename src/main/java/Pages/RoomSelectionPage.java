package Pages;

import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import Utilities.GenericActions;

public class RoomSelectionPage {

    WebDriver driver;
    GenericActions genericActions;
    private static final Logger log = LogManager.getLogger(RoomSelectionPage.class);

    public RoomSelectionPage(WebDriver driver) {
        this.driver = driver;
        this.genericActions = new GenericActions(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath ="//h3[contains(text(),'Recommended for')]")
    WebElement recommendedRoomsSection;

    @FindBy(xpath ="//a[span[contains(text(),'Reserve your selection')]]")
    WebElement reserveYourSelectionButton;

    @FindBy(xpath ="(//span[contains(text(),'See availability')])[1]")
    WebElement seeAvailabilityButton;

    @FindBy(xpath ="//div[ul[li[contains(text(),'It only takes 2 minutes')]]]/preceding-sibling::div//button")
    WebElement reserveButton;

    @FindBy(id ="user-details-heading")
    WebElement bookingDetailsPageTitle;

    @FindBy(xpath ="//td[@class='roomName']//span[@class='hprt-roomtype-icon-link ']")
    List<WebElement> roomTypeList;

    @FindBy(xpath ="//td[@class='roomName']//span[@class='bui-f-font-featured']")
    List<WebElement> roomsCountList;

    @FindBy(xpath = "//div[@id='hp_availability_style_changes']//span[@class='prco-valign-middle-helper']")
    List<WebElement> roomPriceList;

    @FindBy(xpath = "//select[@class='hprt-nos-select js-hprt-nos-select']")
    WebElement roomQuantityDropdownList;

    public void recommendedRoomsDisplayed() {
        if(recommendedRoomsSection.isDisplayed()){
            log.info("Recommended rooms section is displayed.");
            for(int i=0; i<roomTypeList.size(); i++){
                //String count = roomsCountList.get(i).getText();
                log.info("Recommended Room Type: " + roomTypeList.get(i).getText());
            }
        }
    }

    public void clickReserveYourSelectionButton() throws Exception{
        genericActions.clickAction(reserveYourSelectionButton, reserveYourSelectionButton.getText());
        genericActions.clickAction(seeAvailabilityButton, seeAvailabilityButton.getText());
    }

    public void clickReserveButton() throws Exception{
        if(genericActions.isDisplayedAction(reserveButton)){
            log.info("Reserve button is displayed.");
            genericActions.clickAction(reserveButton, reserveButton.getText());
        }
        else{
            log.info("Reserve Button is NOT displayed");
        }
        
        
    }

    public void navigateToBookingDetailsPage() {
        if(genericActions.isDisplayedAction(bookingDetailsPageTitle)){
            log.info("Booking details page loaded successfully.");
        }
    }

    public void selectRoomWithLeastPrice(String roomCount) {
        Integer leastPrice = Integer.MAX_VALUE;
        int leastPriceIndex = -1;

        for(int i=0; i<roomPriceList.size(); i++){
            Integer price = Integer.parseInt(roomPriceList.get(i).getText().substring(2));
            log.info("Room Price: " + price);
            if(price < leastPrice){
                leastPrice = price;
                leastPriceIndex = i;
            }
        }
        genericActions.visibilityWaitAction(driver.findElement(By.xpath("(//select[@class='hprt-nos-select js-hprt-nos-select'])[" + (leastPriceIndex+1) + "]")));
        Select roomQuantityDropdown = new Select(driver.findElement(By.xpath("(//select[@class='hprt-nos-select js-hprt-nos-select'])[" + (leastPriceIndex+1) + "]")));
        roomQuantityDropdown.selectByValue(roomCount);
    }
}
