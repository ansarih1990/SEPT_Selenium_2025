Feature: "Validate the Login functionlity"

Scenario: "Validate with invalid Data"
Given user click Product Managnement link
Then Validate Login functionlity With inValid data as "admin" and "test@123" and "Invalid username or password"
And I Logout