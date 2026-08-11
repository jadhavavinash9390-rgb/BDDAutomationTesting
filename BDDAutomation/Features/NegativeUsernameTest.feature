Feature: Login User

Scenario: Login with Invalid Username

Given User should Open page
When User should Type username incorrectUser into Username field
And User should Type password Password123 into Password field
Then User should Push Submit button
When User should Verify error message is displayed
Then User should Verify error message text is Your username is invalid!