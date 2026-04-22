@ui
Feature: Login Functionality
Scenario: Successful Login with Valid Credentials
Given the user open the Login page
When the user enters valid username and password
Then the user should be redirected to the dashboard page