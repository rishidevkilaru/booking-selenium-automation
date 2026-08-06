package Pages;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.GenericActions;

public class HotelSelectionPage {

    WebDriver driver;
    GenericActions genericActions;

    public HotelSelectionPage(WebDriver driver) {
        this.driver = driver;
        this.genericActions = new GenericActions(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//legend[h2[span[contains(text(),'Property rating')]]]//following-sibling::div)[2]//div[@data-testid='filters-group-label-content']")
    List<WebElement> propertyRatingFilterText;

    @FindBy(xpath = "(//legend[h2[span[contains(text(),'Property rating')]]]//following-sibling::div)[2]//span[@class='c850687b9b']")
    List<WebElement> propertyRatingFilterCheckBox;

    @FindBy(xpath = "//legend[h2[span[contains(text(),'Meals')]]]//following-sibling::div//div[@class='f5a6d1abf5']")
    List<WebElement> mealPlanFilterText;

    @FindBy(xpath = "//legend[h2[span[contains(text(),'Meals')]]]//following-sibling::div//span[@class='c850687b9b']")
    List<WebElement> mealPlanFilterCheckBox;

    @FindBy(xpath = "//legend[h2[span[contains(text(),'Review score')]]]//following-sibling::div//div[@class='f5a6d1abf5']")
    List<WebElement> reviewScoreFilterText;

    @FindBy(xpath = "//legend[h2[span[contains(text(),'Review score')]]]//following-sibling::div//span[@class='c850687b9b']")
    List<WebElement> reviewScoreFilterCheckBox;

    @FindBy(xpath = "//div[@class='cca574b93c']//div[@data-testid='property-card']//div[@data-testid='title']")
    List<WebElement> hotelNamesTitleList;

    @FindBy(xpath = "(//div[@class='fc835e65e6'])[1]")
    WebElement budgetSliderLeftHandle;

    @FindBy(xpath = "(//div[@class='fc835e65e6'])[2]")
    WebElement budgetSliderRightHandle;

    @FindBy(xpath = "//span[contains(text(),'Overview')]")
    WebElement hotelOverviewTabView;

    public void selectFilters(String propertyRating, String reviewScore, String mealPlan) throws Exception{
        for(int i=0;i<propertyRatingFilterText.size();i++){
            if(genericActions.getTextAction(propertyRatingFilterText.get(i)).contains(propertyRating)){
                genericActions.clickAction(propertyRatingFilterCheckBox.get(i));
                break;
            }
        }
        for(int i=0;i<reviewScoreFilterText.size();i++){
            if(genericActions.getTextAction(reviewScoreFilterText.get(i)).contains(reviewScore)){
                genericActions.clickAction(reviewScoreFilterCheckBox.get(i));
                break;
            }
        }
        for(int i=0;i<mealPlanFilterText.size();i++){
            if(genericActions.getTextAction(mealPlanFilterText.get(i)).contains(mealPlan)){
                genericActions.clickAction(mealPlanFilterCheckBox.get(i));
                break;
            }
        }
    }

    public void filteredHotelsLoadCheck() throws Exception{
        Thread.sleep(1500);
        System.out.println(genericActions.getTextAction(hotelNamesTitleList.get(0)));
    }

    public void clickHotelNameTitle(String hotelName) {
        for(int i=0;i<hotelNamesTitleList.size();i++){
            if(genericActions.getTextAction(hotelNamesTitleList.get(i)).equalsIgnoreCase(hotelName)){
                genericActions.clickAction(hotelNamesTitleList.get(i));
                break;
            }
        }
    }

    public void hotelPageLoadCheck() throws Exception{
        Set<String> windowHandles = driver.getWindowHandles();
        Iterator<String> windows = windowHandles.iterator();
        String parentWindow = windows.next();
        String childWindow = windows.next();
        driver.switchTo().window(childWindow);
        System.out.println(genericActions.getTextAction(hotelOverviewTabView));
    }

}
