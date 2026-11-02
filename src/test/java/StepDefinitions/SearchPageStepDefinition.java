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
    TestContextUtility testContextUtility;

    public SearchPageStepDefinition(TestContextUtility testContextUtility){
        this.pageObjects = new PageObjects(testContextUtility);
        this.searchPage = pageObjects.searchPageObject();
        this.testContextUtility = testContextUtility;
    }

    @When("user enter location in enter destination field")
    public void user_enter_location_in_enter_destination_field() throws Exception{
            searchPage.enterDestination(testContextUtility.getData("Location"));
    }

    @And("user select fromdate and todate and month as fromMonthYear and toMonthYear")
    public void user_select_fromdate_and_todate_and_month_as_fromMonthYear_and_toMonthYear() {
        searchPage.selectDates(testContextUtility.getData("FromDate"), testContextUtility.getData("ToDate"), testContextUtility.getData("FromMonthYear"), testContextUtility.getData("ToMonthYear"));
    }

    @And("user select number of guests by adults and children and rooms and children ages")
    public void user_select_number_of_guests_by_adults_and_children_and_rooms_and_children_ages() throws Exception{
        searchPage.selectOccupanctConfig(testContextUtility.getData("Adults"), testContextUtility.getData("Children"), testContextUtility.getData("Rooms"), testContextUtility.getData("Child1Age"), testContextUtility.getData("Child2Age"), testContextUtility.getData("Child3Age"), testContextUtility.getData("Child4Age"));
    }

    @When("user enter {string} in Enter destination field")
    public void user_enter_in_enter_destination_field(String location) throws Exception{
            searchPage.enterDestination(location);
    }

    @And("user select dates as {string} and {string} and month as {string} and {string}")
    public void user_select_dates(String fromDate, String toDate, String fromMonthYear, String toMonthYear) {
        searchPage.selectDates(fromDate, toDate, fromMonthYear, toMonthYear);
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
