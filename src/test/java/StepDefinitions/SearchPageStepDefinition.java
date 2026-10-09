package StepDefinitions;

import PageObjects.PageObjects;
import Pages.SearchPage;
import Utilities.TestContextUtility;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchPageStepDefinition {

    SearchPage searchPage;
    PageObjects pageObjects;

    public SearchPageStepDefinition(TestContextUtility testContextUtility){
        this.pageObjects = new PageObjects(testContextUtility);
        this.searchPage = pageObjects.searchPageObject();
    }

    @When("user enter {string} in Enter destination field")
    public void user_enter_in_enter_destination_field(String location) throws Exception{
            searchPage.enterDestination(location);
    }

    @And("user select dates as {string} and {string} and month as {string} and {string}")
    public void user_select_dates(String fromDate, String toDate, String fromMonth, String toMonth) {
        searchPage.selectDates(fromDate, toDate, fromMonth, toMonth);
    }

    @And("user select number of guests by {string} and {string} and Rooms by {string} and children ages as {string} and {string} and {string} and {string}")
    public void user_select_number_of_guests_and_rooms(String adults, String children, String rooms, String child1Age, String child2Age, String child3Age, String child4Age) throws Exception{
        searchPage.selectOccupanctConfig(adults, children, rooms, child1Age, child2Age, child3Age, child4Age);
    }

    @And("user click on search button")
    public void user_click_on_search_button() {
        searchPage.clickSearchButton();
    }

    @Then("user sees the list of hotels for the given location")
    public void user_sees_the_list_of_hotels_for_the_given_location() throws Exception{
        searchPage.verifySearchResults();
    }

}
