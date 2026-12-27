Feature: Product Page

  Background:
    Given the user is on the homepage
    When the user navigates to products page

  @Smoke
  Scenario: TC_PROD_01	View all products page

    Then the product list should displayed
    And the page title should be "ALL PRODUCTS"

  @Positive
  Scenario: TC_PROD_02	Search for a product

    And search for "Top" is search box
#    Then the page title should be "SEARCHED PRODUCTS "
    And Only matching "Top" products are visible

  @Positive
  Scenario: TC_PROD_03 View product detail page

    And search for "Top" is search box
    And click "View Product" on any product
    Then product details are visible.

  @Smoke
  Scenario: TC_PROD_04	Add product to cart from listing

    And click add to cart on any product
    And click on Continue Shopping
    Then same product is added to the cart.
