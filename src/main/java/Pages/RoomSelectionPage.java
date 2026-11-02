package Pages;

import java.util.List;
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
            System.out.println("Recommended rooms section is displayed.");
            for(int i=0; i<roomTypeList.size(); i++){
                //String count = roomsCountList.get(i).getText();
                System.out.println("Recommended Room Type: " + roomTypeList.get(i).getText());
            }
        }
    }

    public void clickReserveYourSelectionButton() throws Exception{
        genericActions.clickAction(reserveYourSelectionButton);
        System.out.println("Reserve your selection button is clicked.");
        Thread.sleep(1000);
        genericActions.clickAction(seeAvailabilityButton);
        System.out.println("seeAvailabilityButton button is clicked.");
        Thread.sleep(2000);
        // System.out.println("See availability button is displayed and clicked.");
    }

    public void clickReserveButton() throws Exception{
        if(genericActions.isDisplayedAction(reserveButton)){
            System.out.println("Reserve button is displayed.");
            genericActions.clickAction(reserveButton);
            Thread.sleep(4000);
        }
        else{
            System.out.println("Reserve Button is NOT displayed");
        }
        
        
    }

    public void navigateToBookingDetailsPage() {
        if(genericActions.isDisplayedAction(bookingDetailsPageTitle)){
            System.out.println("Booking details page loaded successfully.");
        }
    }

    public void selectRoomWithLeastPrice(String roomCount) {
        Integer leastPrice = Integer.MAX_VALUE;
        int leastPriceIndex = -1;

        for(int i=0; i<roomPriceList.size(); i++){
            Integer price = Integer.parseInt(roomPriceList.get(i).getText().substring(2));
            System.out.println("Room Price: " + price);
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
