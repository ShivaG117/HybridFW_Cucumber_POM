Feature: Login validation

Background:
Given when user is on login page

  @Login
Scenario Outline: Login validation with valid credentials
When user enters the <"userId">
And user enters the <"password">
And user clicks on Login button
Then page title should be "GTPL Bank Manager HomePage"

    Examples:
    | userId    | password  |
    | mngr26593 | 12!@      |

    @Login
Scenario: Login validation with invalid credentials
When user enters the userId "mngr26593"
And user enters the password "1234"
And user clicks on Login button
Then new alert triggered and message should be "User is not valid"