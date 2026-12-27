Feature: Products and Brands API

  @API @Smoke
  Scenario: TC_API_01 - Get all products returns 200 and list is not empty
    When I send a GET request to "/api/productsList"
    Then the response status code should be 200
    And the response body responseCode should be 200
    And the products list should not be empty

  @API @Negative
  Scenario: TC_API_03 - POST to products list returns method not supported
    When I send a POST request to "/api/productsList" with no body
    Then the response status code should be 200
    And the response body responseCode should be 405
    And the response message should be "This request method is not supported."

  @API @Smoke
  Scenario: TC_API_04 - Get all brands returns 200 and list is not empty
    When I send a GET request to "/api/brandsList"
    Then the response status code should be 200
    And the response body responseCode should be 200
    And the brands list should not be empty

  @API @Positive
  Scenario: TC_API_05 - Search product with valid name returns results
    When I send a POST request to "/api/searchProduct" with param "search_product" as "top"
    Then the response status code should be 200
    And the response body responseCode should be 200
    And the products list should not be empty

  @API @Negative
  Scenario: TC_API_06 - Search product with missing param returns 400
    When I send a POST request to "/api/searchProduct" with no body
    Then the response status code should be 200
    And the response body responseCode should be 400
    And the response message should be "Bad request, search_product parameter is missing in POST request."
