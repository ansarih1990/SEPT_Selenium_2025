Feature: "Login Testcases with parameter concept"

@parameter @login @smoke
Scenario: "Login with valid data using prameter"
Given User open chrome browser
When User enter username as "admin" and password as "Test@1234567"
And User click login button 
Then user validate home page title "bspark"
And user close browser

#Data driven testing

@datadriven
Scenario Outline: "Create multiple users"
 Given I want create user with name "<name>"
 When My age is  <value>
 Then I verify the "<status>"

Examples: 
    | name   | value  | status  |
    | Bala   |     5  | success |
    | Bala   |     5  | success |
    | John   |     9  | success |
    | Shivya |     15 | fail    |