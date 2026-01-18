Feature: to perform test on login form with multiple inputs

Scenario: to perform smoke testing with multiple inputs
Given when user is on login page
When user will enter <username>
And user will enter <password>
Then user will click on login button

Examples:

|username|password|
|abcd1234|123456|
|354545|ytyt|
|Admin|admin123|
