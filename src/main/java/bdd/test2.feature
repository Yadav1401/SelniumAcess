Feature: Add a new employee in OrangeHRM

Scenario: Successfully add a new employee

Given we are on login page of OrangeHRM
When we will enter valid username in username field
And we will enter valid password in password field
Then we will click on login button

When we click on PIM module
And we click on the Add button
And we enter employee details
And we click on the save button
Then the employee should be added successfully
