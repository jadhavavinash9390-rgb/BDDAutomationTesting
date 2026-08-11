Feature: Login User with incorrect email and password

Scenario: Login with invalid email and password
Given User should Launch Edge browser
When User should Navigate to url 'http://automationexercise.com'
When User should Verify home page is visible successfully
Then Click on 'Signup / Login' button
Then Verify 'Login to your account' is visible
And Enter incorrect email address and password
When Click 'login' button
Then Verify error message 'Your email or password is incorrect!' is visible