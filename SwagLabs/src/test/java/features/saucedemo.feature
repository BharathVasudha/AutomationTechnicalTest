Feature: Add highest priced item to cart

  Scenario: Login and add the highest price item to the cart (without sort)
    Given user is on the SauceDemo login page
    When user logs in with valid credentials
    And user prints all product prices
    And user selects the highest priced item and adds it to the cart
    Then user should be able to verify the item is added to the cart
