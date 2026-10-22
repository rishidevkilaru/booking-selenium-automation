package StepDefinitions;

import Pages.RoomSelectionPage;
import Utilities.TestContextUtility;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import PageObjects.PageObjects;

public class RoomSelectionStepDefinition {

    RoomSelectionPage roomSelectionPage;
    PageObjects pageObjects;

    public RoomSelectionStepDefinition(TestContextUtility testContextUtility){
        this.pageObjects = new PageObjects(testContextUtility);
        this.roomSelectionPage = pageObjects.roomSelectionPageObject();
    }

    @When("user sees the recommended rooms from the hotel details page")
    public void user_sees_the_recommended_rooms_from_the_hotel_details_page() {
        roomSelectionPage.recommendedRoomsDisplayed();
    }

    @Then("user click on Reserve Selection button")
    public void user_click_on_reserve_your_selection_button() throws Exception{
        roomSelectionPage.clickReserveYourSelectionButton();
    }
    
    @Then("user confirms the room selection by clicking Reserve button")
    public void user_confirms_the_room_selection_by_clicking_button() throws Exception{
        roomSelectionPage.clickReserveButton();
    }

    @And("user is navigated to booking details page")
    public void user_is_navigated_to_booking_details_page() {
        roomSelectionPage.navigateToBookingDetailsPage();
    }

    @Then("user selects the {string} with the least price from the hotel details page")
    public void user_selects_the_room_with_the_least_price_from_the_hotel_details_page(String roomCount) {
       roomSelectionPage.selectRoomWithLeastPrice(roomCount);
    }

}
