Feature: Place Order

  Scenario Outline: Order Placed Successfully
    Given the user is on Login
    When the user enter email as "<email>" and password "<password>" and click login button
    Then user should validate logout button
    When the user select the product
    And adds the product to the cart
    Then the product should be visible in the cart
    When the user proceeds to checkout
    And selects shipping address and payment methods
    Then confirms the order
    Then the user should see the message "Your order has been successfully processed!"

     Examples: 
      | email               | password |
      | nibbe.sahoo@gmail.com | Nibedita@123  |
      
  Scenario Outline: Order Placed Failure
  Given the user is on Login
  When the user enter email as "<email>" and password "<password>" and click login button
  Then user should validate logout button
  When the user search the product
  Then the user should see the error message "No products were found that matched your criteria."
	
	Examples: 
      | email               | password |
      | nibbe.sahoo@gmail.com | Nibedita@123  |
      
   