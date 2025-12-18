Feature: Login Functionality of Demo Web Shop

  Scenario Outline: Login Successful
    Given the user is on Login
    When the user enter email as "<email>" and password "<password>" and click login button
    Then user should validate logout button

Examples: 
      | email               | password |
      | nibbe.sahoo@gmail.com | Nibedita@123  |
   

  Scenario Outline: Login  Failure
    Given the user is on Login
    When the user enter email as "<email>" and password "<password>" and click login button
    Then the user validates the error message

Examples: 
      | email               | password |
      | nibbe.sahoo@gmail.com | Ni@123  |

  

   