Feature: Login User

Scenario: Successful Login with Valid Credentials

Given User should Open page
When User should Type username student into Username field
And User should Type password Password123 into Password field
Then User should Push Submit button
When User should Verify new page URL contains practicetestautomation.com/logged-in-successfully/
And User should Verify new page contains expected text Congratulations or successfully logged in
Then User should Verify Log out button is displayed on the new page