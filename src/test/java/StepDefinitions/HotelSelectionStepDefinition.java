package StepDefinitions;

import PageObjects.PageObjects;
import Pages.HotelSelectionPage;
import Utilities.TestContextUtility;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HotelSelectionStepDefinition {

    HotelSelectionPage hotelSelectionPage;
    PageObjects pageObjects;

    public HotelSelectionStepDefinition(TestContextUtility testContextUtility) {
        this.pageObjects = new PageObjects(testContextUtility);
        this.hotelSelectionPage = pageObjects.hotelSelectionPageObject();
    }

    @When("user select filters as {string} and {string} and {string}")
    public void user_select_filters(String propertyRating, String reviewScore, String mealPlan) throws Exception{
        hotelSelectionPage.selectFilters(propertyRating, reviewScore, mealPlan);
    }

    @Then("user sees list of hotels")
    public void user_sees_list_of_hotels() throws Exception{
        hotelSelectionPage.filteredHotelsLoadCheck();
    }

    @When("user select hotel by {string}")
    public void user_select_hotel_by(String hotelName) {
        hotelSelectionPage.clickHotelNameTitle(hotelName);
    }

    @Then("user lands on the hotel details page")
    public void user_sees_the_hotel_details_page() throws Exception {    
        hotelSelectionPage.hotelPageLoadCheck();
    }

    @Then("user select hotel with the the least price")
    public void user_select_hotel_with_the_the_least_price() {
         hotelSelectionPage.selectHotelWithLeastPrice();
    }

}
