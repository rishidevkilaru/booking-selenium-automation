Feature: User select hotel from the results from search page

Background: User login and search for hotels by location
Given user is on login page
When user enter emailaddress as "rishidevkilaru2995@gmail.com"
Then user click on "Continue with Email" button
Then user be logged into application successfully
When user enter "Madikeri" in Enter destination field
And user select dates as "29" and "2" and month as "August" and "September"
And user select number of guests by "5" and "2" and Rooms by "3" and children ages as "11" and "3" and "13" and "0"
And user click on "Search" button
Then user sees the list of hotels for the given location

Scenario Outline: User select hotel from the results from search page
When user select filters as "<PropertyRating>" and "<ReviewScore>" and "<MealPlan>"
Then user sees list of hotels
When user select hotel by "<HotelName>"
Then user lands on the hotel details page
Examples:
|PropertyRating|ReviewScore|MealPlan|HotelName|
|5 stars|Very Good|Breakfast included|The Birchwood Retreat, Madikeri, Coorg|