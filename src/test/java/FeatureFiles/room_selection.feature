Feature: This feature file is used to test the room selection functionality of the application

@Regression
Scenario Outline: User select room from the results from search page using Excel test data
Given user is on login page
And user loads test data for "<TestCaseId>" from sheet "RoomSelectionTestData"
When user enter emailaddress
Then user click on "Continue with Email" button
Then user be logged into application successfully
When user enter location in enter destination field
And user select fromdate and todate and month as fromMonthYear and toMonthYear
And user select number of guests by adults and children and rooms and children ages
And user click on "Search" button
Then user sees the list of hotels for the given location
When user select filters of PropertyRating, ReviewScore and MealPlan
Then user sees list of hotels
When user select hotel by hotel name
Then user lands on the hotel details page
When user sees the recommended rooms from the hotel details page
Then user click on Reserve Selection button
Then user confirms the room selection by clicking Reserve button
And user is navigated to booking details page
Examples:
|TestCaseId|
|TC001|
#|TC002|

# Background: User login, search for hotels by location and select the rooms in the selected hotel
# Given user is on login page
# When user enter emailaddress as "rishidevkilaru2995@gmail.com"
# Then user click on "Continue with Email" button
# Then user be logged into application successfully
# When user enter "Madikeri" in Enter destination field
# And user select dates as "28" and "1" and month as "March" and "April"
# And user select number of guests by "2" and "1" and Rooms by "1" and children ages as "5" and "0" and "0" and "0"
# And user click on "Search" button
# Then user sees the list of hotels for the given location

# Scenario Outline: User select recommended room selection from a 5 star resort
# When user select filters as "5 stars" and "Very Good" and "Breakfast included"
# Then user sees list of hotels
# When user select hotel by "Taj Madikeri Resort & Spa Coorg"
# Then user lands on the hotel details page
# When user sees the recommended rooms from the hotel details page
# Then user click on Reserve Selection button
# Then user confirms the room selection by clicking Reserve button
# And user is navigated to booking details page

# Scenario Outline: User select room from budget friendly hotel
# When user select filters as "3 stars" and "Pleasant" and ""
# Then user sees list of hotels
# Then user select hotel with the the least price
# Then user lands on the hotel details page
# Then user selects the "<Rooms>" with the least price from the hotel details page
# Then user confirms the room selection by clicking Reserve button
# And user is navigated to booking details page
# Examples:
# | Rooms |
# | 1 |