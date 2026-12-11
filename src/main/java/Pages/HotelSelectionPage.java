package Pages;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Utilities.GenericActions;

public class HotelSelectionPage {

    WebDriver driver;
    GenericActions genericActions;
    private static final Logger log = LogManager.getLogger(HotelSelectionPage.class);

    public HotelSelectionPage(WebDriver driver) {
        this.driver = driver;
        this.genericActions = new GenericActions(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//legend[h2[span[span[contains(text(),'Property rating')]]]]//following-sibling::div)[2]//div/label/span/div/div/div")
    List<WebElement> propertyRatingFilterText;

    @FindBy(xpath = "(//legend[h2[span[span[contains(text(),'Property rating')]]]]//following-sibling::div)[2]//span[@class='c850687b9b']")
    List<WebElement> propertyRatingFilterCheckBox;

    @FindBy(xpath = "//legend[h2[span[contains(text(),'Meals')]]]//following-sibling::div/div/label/span/div/div/div")
    List<WebElement> mealPlanFilterText;

    @FindBy(xpath = "//legend[h2[span[contains(text(),'Meals')]]]//following-sibling::div//span[@class='c850687b9b']")
    List<WebElement> mealPlanFilterCheckBox;

    @FindBy(xpath = "//legend[h2[span[contains(text(),'Review score')]]]//following-sibling::div/div/label/span/div/div/div")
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

    @FindBy (xpath = "//div[@class='b1e3b110f3 e5876ef979']/span[@data-testid='price-and-discounted-price']")
    List<WebElement> hotelPriceList;

    public void selectFilters(String propertyRating, String reviewScore, String mealPlan) throws Exception{
        log.info("PropertyRating is: "+propertyRating+", ReviewScore is: "+reviewScore+", MealPlan is: "+mealPlan);
        if(propertyRating!=null){
            for(int i=0;i<propertyRatingFilterText.size();i++){
                if(genericActions.getTextAction(propertyRatingFilterText.get(i)).contains(propertyRating)){
                    genericActions.clickAction(propertyRatingFilterCheckBox.get(i), propertyRatingFilterCheckBox.get(i).getText());
                    break;
                }
            }
        }
        if(reviewScore!=null){
            for(int i=0;i<reviewScoreFilterText.size();i++){
                if(genericActions.getTextAction(reviewScoreFilterText.get(i)).contains(reviewScore)){
                    genericActions.clickAction(reviewScoreFilterCheckBox.get(i), reviewScoreFilterCheckBox.get(i).getText());
                    break;
                }
            }
        }
        if(mealPlan!=null && mealPlan.contains("All")){
            for(int i=0;i<mealPlanFilterText.size();i++){
                if(genericActions.getTextAction(mealPlanFilterText.get(i)).contains(mealPlan)){
                    genericActions.clickAction(mealPlanFilterCheckBox.get(i), mealPlanFilterCheckBox.get(i).getText());
                    break;
                }
            }
        }
    }

    public void filteredHotelsLoadCheck() throws Exception{
        log.info(genericActions.getTextAction(hotelNamesTitleList.get(0)));
    }

    public void clickHotelNameTitle(String hotelName) {
        for(int i=0;i<hotelNamesTitleList.size();i++){
            if(genericActions.getTextAction(hotelNamesTitleList.get(i)).equalsIgnoreCase(hotelName)){
                genericActions.clickAction(hotelNamesTitleList.get(i), hotelNamesTitleList.get(i).getText());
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
        log.info(genericActions.getTextAction(hotelOverviewTabView));
    }

    public void selectHotelWithLeastPrice(){
        int leastPriceIndex = 0;
        int leastPrice = Integer.MAX_VALUE;
        for(int i=0;i<hotelPriceList.size();i++){
            int price = Integer.parseInt(hotelPriceList.get(i).getText().substring(2).replaceAll(",",""));
            log.info("Hotel name is: "+genericActions.getTextAction(hotelNamesTitleList.get(i))+"and price is: "+ price);
            if(price < leastPrice){
                leastPrice = price;
                leastPriceIndex = i;
            }
        }
        System.out.println("Hotel Least price is: "+ leastPrice);
        genericActions.clickAction(hotelNamesTitleList.get(leastPriceIndex), hotelNamesTitleList.get(leastPriceIndex).getText());
    }

}
