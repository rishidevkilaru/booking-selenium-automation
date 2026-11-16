Feature: User search for hotels by location

# Background: User is on Booking.com home page
# Given user is on login page
# And user loads test data for "<TestCaseId>" from sheet "LoginPageTestData"
# When user enter emailaddress
# Then user click on "Continue with Email" button
# Then user be logged into application successfully

Scenario Outline: User is on Booking.com page and search for hotels by location using Excel Data
Given user is on login page
And user loads test data for "<TestCaseId>" from sheet "SearchPageTestData"
When user enter emailaddress
Then user click on "Continue with Email" button
Then user be logged into application successfully
When user enter location in enter destination field
And user select fromdate and todate and month as fromMonthYear and toMonthYear
And user select number of guests by adults and children and rooms and children ages
And user click on "Search" button
Then user sees the list of hotels for the given location

Examples:
|TestCaseId|
|TC001|


# Scenario Outline: User search for hotels by location
# When user enter "<Location>" in Enter destination field
# And user select dates as "<FromDate>" and "<ToDate>" and month as "<FromMonth>" and "<ToMonth>"
# And user select number of guests by "<Adults>" and "<Children>" and Rooms by "<Rooms>" and children ages as "<Child1Age>" and "<Child2Age>" and "<Child3Age>" and "<Child4Age>"
# And user click on "Search" button
# Then user sees the list of hotels for the given location

# Examples:
# |Location|FromDate|ToDate|FromMonth|ToMonth|Adults|Children|Child1Age|Child2Age|Child3Age|Child4Age|Rooms|
# |Madikeri|22|28|November|November|6|4|8|5|13|3|3|