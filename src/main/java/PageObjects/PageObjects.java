package PageObjects;

import org.openqa.selenium.WebDriver;

import Pages.HotelSelectionPage;
import Pages.LoginPage;
import Pages.SearchPage;
import Pages.RoomSelectionPage;
import Utilities.TestContextUtility;

public class PageObjects {

    WebDriver driver;
    LoginPage loginPage;
    SearchPage searchPage;
    HotelSelectionPage hotelSelectionPage;
    RoomSelectionPage roomSelectionPage;

    public PageObjects(TestContextUtility testContextUtility){
        this.driver = testContextUtility.driver;
    }

    public  LoginPage loginPageObject(){
        return loginPage = new LoginPage(driver);
    }

    public SearchPage searchPageObject(){
        return searchPage = new SearchPage(driver);
    }

    public HotelSelectionPage hotelSelectionPageObject(){
        return hotelSelectionPage = new HotelSelectionPage(driver);
    }

    public RoomSelectionPage roomSelectionPageObject(){
        return roomSelectionPage = new RoomSelectionPage(driver);
    }

}
