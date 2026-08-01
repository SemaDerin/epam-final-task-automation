Feature: Checkout process

  Background:
    Given user is logged into the application


  Scenario: Successful checkout with a product

    When user adds a product to the cart
    And user opens the cart page

    Then product should be displayed in the cart

    When user proceeds to checkout
    And user enters checkout information
    And user completes the order

    Then order should be completed successfully