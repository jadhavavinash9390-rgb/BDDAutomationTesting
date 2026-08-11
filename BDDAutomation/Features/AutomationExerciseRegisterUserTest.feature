Feature: Register User

Scenario: Successful User Registration

Given User should Launch browser
When User should Navigate to url http://automationexercise.com
When User should Verify home page is visible successfully
Then User should Click on 'Signup / Login' button
Then User should Verify 'New User Signup!' is visible
And User should Enter name and email address
When User should Click 'Signup' button
Then User should Verify 'ENTER ACCOUNT INFORMATION' is visible
And User should Fill details: Title, Name, Email, Password, Date of birth
And User should Select checkbox 'Sign up for our newsletter!'
And User should Select checkbox 'Receive special offers from our partners!'
And User should Fill details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number
When User should Click 'Create Account' button
Then User should Verify 'ACCOUNT CREATED!' is visible
And User should Click 'Continue' button
Then User should Verify 'Logged in as username' is visible
When User should Click 'Delete Account' button
Then User should Verify 'ACCOUNT DELETED!' is visible and click 'Continue' button