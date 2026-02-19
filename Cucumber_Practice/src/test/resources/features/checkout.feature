@ignore
Feature: SauceDemo Checkout Flow

  Scenario: Successful login and complete checkout

    Given User is on login page
    When User enters valid username and password
    And User clicks login button
    And User adds products to cart
    And User removes one product
    And User proceeds to checkout
    And User enters checkout information
    And User completes the purchase
    Then Order should be placed successfully
