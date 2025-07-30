Feature: Login Feature

Background:
  Given User is on login page

Scenario Outline: Attempt login with various credentials
  When User enters username "<username>" and password "<password>"
  Then Home page should be displayed "<message>"

Examples:
| username                         | password     | message|
                 
| ranjithbabu@myingage.com        | Venkat@2022  |Dashboards|
|                                  | Venkat@2022  |Email is a required field!|
| ranjit@myingage.com             | Venkat@2022  |User not found|
| ranjithbabu@myingage.com        | Venkat@22    |Specified email/password is incorrect.|
|         |         |Please enter a valid email ID and password|
| ranjithbabu@myingage.com        |                             |Paswword can't be empty|
 

