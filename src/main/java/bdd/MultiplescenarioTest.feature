Feature: to perform multiple scenarios

Background: to automate login form
Given we are on login page
When we will enter a valid username in username field
And we will enter a valid password in password field of OrangeHRM
Then will click on login button

Scenario: to perform  mouse hover on every menu options
When we will mouse hover on Admin option
And we will mouse hover on PIM option 
When we will mouse hover on Leave option
And we will mouse hover on Time option
When we will mouse hover on Recruitment option
And we will mouse hover on My Info option 
When we will mouse hover on Performance option
And we will mouse hover on Dashboard option
When we will mouse hover on Directory option
And we will mouse hover on Maintenance option
When we will mouse hover on Claim option
Then we will mouse hover on Buzz option

Scenario: to add multiple employee in PIM option 
When we will navigate to PIM option and click on add button 
And we will enter <firstname> in firstname field
When we will enter <middlename> in middlename field
And we will enter <lastname> in lastname field
Then we will click on save button

Examples:

|firstname|middlename|lastname|
|Rizwan|Abcd|Patel| 
|Saloni|tvs|Patil|