Feature: User search for hotels by location

Background: User is on Booking.com home page
Given user is on login page
When user enter emailaddress as "rishidevkilaru2995@gmail.com"
Then user click on "Continue with Email" button
Then user be logged into application successfully


Scenario Outline: User search for hotels by location
When user enter "<Location>" in Enter destination field
And user select dates as "<FromDate>" and "<ToDate>" and month as "<FromMonth>" and "<ToMonth>"
And user select number of guests by "<Adults>" and "<Children>" and Rooms by "<Rooms>"
And user click on "Search" button
Then user sees the list of hotels for the given location
Examples:
|Location|Adults|Children|Rooms|FromDate|ToDate|FromMonth|ToMonth|
|Hyderabad|6|0|2|28|2|September|October|