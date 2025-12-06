
@loginTest
Feature: "Login Testcases"


Background:
Given User open chrome browser

@login
Scenario: "Login with valid data"
When User enter username and password
And User click login button 
Then user validate home page title
And user close browser

@login @smoke
Scenario: "Login with invalid data"
When User enter username and password
And User click login button 
Then user validate error messages
And user close browser
