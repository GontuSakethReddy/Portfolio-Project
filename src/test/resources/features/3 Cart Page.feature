Feature: Cart & Checkout

  Background:
    Given the user is on the homepage

  Scenario: TC_CART_01	Add product and verify in cart
    When the user navigates to products page
    And Go to product detail page
    And Set quantity to "2"
    And click add to cart on product
    And navigates to view cart
    Then Cart shows product with quantity "2". Price and total correct


