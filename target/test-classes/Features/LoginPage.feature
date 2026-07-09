
Feature: Sauce Demo Login Page
Background:
Given user is on login page

Scenario Outline: Verify Login Functionality

When user enters "<username>" and "<password>"
Then user navigated to Dashboard page




Then title is displayed as "Swag Labs"



Then url is displayed as "https://www.saucedemo.com/"    

Examples:
|username|password|
|standard_user|secret_sauce|
|invalid|invalidpassword|
|       |               |                



