package Pages;

import java.time.format.DateTimeFormatter;
import java.time.YearMonth;
import java.util.Locale;
import java.util.ArrayList;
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

public class SearchPage {

    WebDriver driver;
    GenericActions genericActions;
    private static final Logger log = LogManager.getLogger(SearchPage.class);

    public SearchPage(WebDriver driver){
        this.driver = driver;
        this.genericActions = new GenericActions(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "searchbox-horizontal-destination-input")
    WebElement destinationInput;

    @FindBy(xpath = "//div[div[@data-testid='autocomplete-result']]")
    List<WebElement> destinationList;

    @FindBy(xpath = "//button[span[@aria-label='Clear']]")
    WebElement clearDestinationField;

    @FindBy(xpath = "//div[label[contains(text(),'Enter destination')]]/child::div//input")
    WebElement enterDestinationField;

    @FindBy(xpath = "//span[contains(text(),'Select dates')]")
    WebElement selectDates;

    @FindBy(xpath = "//span[contains(text(),'Search')]")
    WebElement searchButton;

    @FindBy(xpath = "//div[@class='d7bd90e008']/h3")
    List<WebElement> calenderMonthList;

    @FindBy(xpath = "//div[@class='d7bd90e008']/child::table/tbody/tr/td")
    List<WebElement> dateList;

    @FindBy(xpath = "//button[@aria-label='Previous month']")
    WebElement previousMonthButton;

    @FindBy(xpath = "//button[@aria-label='Next month']")
    WebElement nextMonthButton;

    @FindBy(xpath = "//button[@data-testid='occupancy-config']")
    WebElement occupancyConfigButton;

    @FindBy(xpath = "//span[@class='e32aa465fd']")
    List<WebElement> adultsChildrenRoomsList;

    @FindBy(xpath = "//h1[@aria-live='assertive']")
    WebElement searchResultsText;

    public void enterDestination(String location) throws Exception{
        String existingDestText = driver.findElement(By.id("searchbox-horizontal-destination-input")).getAttribute("value");
        if(existingDestText!=null && !existingDestText.isEmpty()){
            if(existingDestText.equalsIgnoreCase(location)){
                log.info("Destination field already has the required location.");
            }
            else{
                genericActions.clickAction(clearDestinationField, "clearDestination");
                genericActions.sendKeysAction(enterDestinationField, location);
                log.info("Destination field cleared and new location entered.");
            }
        }
        else{
            genericActions.sendKeysAction(enterDestinationField, location);
            log.info("Destination field is empty and new location entered.");
        }
    }

    public void selectDates(String fromDate, String toDate, String fromMonthYear, String toMonthYear) {
        genericActions.clickAction(selectDates, selectDates.getText());
        boolean flag1 = true;
        boolean flag2 = true;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);
        YearMonth givenFromYearMonth = YearMonth.parse(fromMonthYear, dtf);
        YearMonth givenToYearMonth = YearMonth.parse(toMonthYear, dtf);

        while(flag1){
            YearMonth currentFromYearMonth = YearMonth.parse(calenderMonthList.get(0).getText(), dtf);
            if(givenFromYearMonth.equals(currentFromYearMonth)){
                for(int j=0;j<dateList.size();j++){
                    if(dateList.get(j).getText().equals(fromDate)){
                        dateList.get(j).click();
                        log.info("Selected from date clicked");
                        flag1=false;
                        break;
                    }
                }
            }
            else if(givenFromYearMonth.isBefore(currentFromYearMonth)){
                genericActions.clickAction(previousMonthButton, previousMonthButton.getText());
            }
            else if(givenFromYearMonth.isAfter(currentFromYearMonth)){
                genericActions.clickAction(nextMonthButton, nextMonthButton.getText());
            }
        }

        while(flag2){
            YearMonth currentToYearMonth = YearMonth.parse(calenderMonthList.get(0).getText(), dtf);
            if(givenToYearMonth.equals(currentToYearMonth)){
                for(int j=0;j<dateList.size();j++){
                    if(dateList.get(j).getText().equals(toDate)){
                        dateList.get(j).click();
                        System.out.println("Selected to date clicked");
                        flag2=false;
                        break;
                    }
                }
            }
            else if(givenToYearMonth.isBefore(currentToYearMonth)){
                genericActions.clickAction(previousMonthButton, previousMonthButton.getText());
            }
            else if(givenToYearMonth.isAfter(currentToYearMonth)){
                genericActions.clickAction(nextMonthButton, nextMonthButton.getText());
            }
        }
    }

    public void selectOccupanctConfig(String adults, String children, String rooms, String child1Age, String child2Age, String child3Age, String child4Age) throws Exception{
        genericActions.clickAction(occupancyConfigButton, "OccupancyConfiguration field");
        int adultCount = Integer.parseInt(adultsChildrenRoomsList.get(0).getText());
        int childrenCount = Integer.parseInt(adultsChildrenRoomsList.get(1).getText());
        int roomCount = Integer.parseInt(adultsChildrenRoomsList.get(2).getText());

        //for Adults config
        if(adultCount>Integer.parseInt(adults)){
            int diff1 = adultCount-Integer.parseInt(adults);
            for(int i=0;i<diff1;i++){
                driver.findElement(By.xpath("(//div[label[contains(text(),'Adults')]]/following-sibling::div/button)[1]")).click();
            }
        }
        else if(adultCount<Integer.parseInt(adults)){
            int diff2 = Integer.parseInt(adults)-adultCount;
            for(int i=0;i<diff2;i++){
                driver.findElement(By.xpath("(//div[label[contains(text(),'Adults')]]/following-sibling::div/button)[2]")).click();
            }
        }

         //for Children config
        if(childrenCount>Integer.parseInt(children)){
            int diff1 = childrenCount-Integer.parseInt(children);
            for(int i=0;i<diff1;i++){
                driver.findElement(By.xpath("(//div[label[contains(text(),'Children')]]/following-sibling::div/button)[1]")).click();
            }
        }
        else if(childrenCount<Integer.parseInt(children)){
            int diff2 = Integer.parseInt(children)-childrenCount;
            for(int i=0;i<diff2;i++){
                driver.findElement(By.xpath("(//div[label[contains(text(),'Children')]]/following-sibling::div/button)[2]")).click();
            }
            List<Integer> childAges = new ArrayList<>();
            childAges.add(Integer.parseInt(child1Age.trim()));
            childAges.add(Integer.parseInt(child2Age.trim()));
            childAges.add(Integer.parseInt(child3Age.trim()));
            childAges.add(Integer.parseInt(child4Age.trim()));
            System.out.println("Children ages are: "+childAges);
            for(int c=0;c<Integer.parseInt(children);c++){
                Select childAgeDropdown = new Select(driver.findElement(By.xpath("(//select[@name='age'])["+(c+1)+"]")));
                childAgeDropdown.selectByValue(String.valueOf(childAges.get(c)));
                System.out.println("Child "+(c+1)+" age selected which is "+String.valueOf(childAges.get(c)));
                genericActions.clickAction(occupancyConfigButton, "Again OccupancyConfiguration field");
                //Thread.sleep(1000);
            }
        }

        //for Rooms config
        if(roomCount>Integer.parseInt(rooms)){
            int diff1 = roomCount-Integer.parseInt(rooms);
            for(int i=0;i<diff1;i++){
                driver.findElement(By.xpath("(//div[label[contains(text(),'Rooms')]]/following-sibling::div/button)[1]")).click();
            }
        }
        else if(roomCount<Integer.parseInt(rooms)){
            int diff2 = Integer.parseInt(rooms)-roomCount;
            for(int i=0;i<diff2;i++){
                driver.findElement(By.xpath("(//div[label[contains(text(),'Rooms')]]/following-sibling::div/button)[2]")).click();
            }
        }
    }

    public void clickSearchButton(){
        genericActions.clickAction(searchButton, searchButton.getText());
    }

    public void verifySearchResults() throws Exception{
        String searchResults = genericActions.getTextAction(searchResultsText);
       if(searchResults.toLowerCase().contains("properties found")){
            log.info("Search results are displayed for the given location");
        }
        else{
            log.info("Search results are NOT displayed for the given location");
        }
    }

}
