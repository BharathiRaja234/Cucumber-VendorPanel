Feature: to validate the login functionality

Scenario Outline: to verify login with valid credentials
When user launches the application
And user enters the "<email>"
And user entered the "<password>"
Then clicks the login button

Examples:
|email|password|
|testing.vendor@gmail.com|Test@1234|

Scenario Outline: to verify login with invalid credentials
 When user launches the application
 And user entered invalid "<email>"
 And user entered the valid "<passowrd>"
 Then clicked the login button 
 Examples:
|email|password|
|testing.vendor@gmail|Test@1234|
|testing.vendorgmail.com|Test@1234|
|testing.vendor@.com|Test@1234|
 


