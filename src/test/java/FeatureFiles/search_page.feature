Feature: User search for hotels by location

Background: User is on Booking.com home page
Given user is on login page
When user enter emailaddress as "rishidevkilaru2995@gmail.com"
Then user click on "Continue with Email" button
Then user be logged into application successfully


Scenario Outline: User search for hotels by location
When user enter "<Location>" in Enter destination field
And user select dates as "<FromDate>" and "<ToDate>" and month as "<FromMonth>" and "<ToMonth>"
And user select number of guests by "<Adults>" and "<Children>" and Rooms by "<Rooms>" and children ages as "<Child1Age>" and "<Child2Age>" and "<Child3Age>" and "<Child4Age>"
And user click on "Search" button
Then user sees the list of hotels for the given location

Examples:
|Location|FromDate|ToDate|FromMonth|ToMonth|Adults|Children|Child1Age|Child2Age|Child3Age|Child4Age|Rooms|
|Madikeri|22|28|November|November|6|4|8|5|13|3|3|