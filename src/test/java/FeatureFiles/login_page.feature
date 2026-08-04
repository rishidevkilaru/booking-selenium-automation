Feature: Booking.com Login Page Functionality

Scenario Outline: User login with Email Address
Given user is on login page
When user enter emailaddress as "<EmailAddress>"
Then user click on "Continue with Email" button
Then user be logged into application successfully
Examples:
|EmailAddress|
|rishidevkilaru2995@gmail.com|

# @ContinueWithGoogleLogin
# Scenario Outline: User login with Google account
# Given user is on login page
# When user click on google login link
# Then user enter "<EmailAddress>" and "<Password>" in google login page
# And user click on "Continue" button
# Then user be logged into application successfully
# Examples:
# |EmailAddress|Password|
# |rishidevkilaru2995@gmail.com|xxxxxxxxxx|