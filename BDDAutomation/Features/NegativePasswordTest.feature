Feature: Login User

Scenario: Login with Invalid Password

Given User should Open page
When User should Type username student into Username field
And User should Type password incorrectPassword into Password field
Then User should Push Submit button
When User should Verify error message is displayed
Then User should Verify error message text is Your password is invalid!