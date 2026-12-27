Feature: User Account API


  @API @Smoke
  Scenario: TC_API_07 - Verify login with valid credentials
    When I send a POST request to "/api/verifyLogin" with email "s@email.com" and password "123"
    Then the response status code should be 200
    And the response body responseCode should be 200
    And the response message should be "User exists!"

  @API @Negative
  Scenario: TC_API_08 - Verify login with invalid credentials returns 404
    When I send a POST request to "/api/verifyLogin" with email "wrong@wrong.com" and password "wrongpass"
    Then the response status code should be 200
    And the response body responseCode should be 404
    And the response message should be "User not found!"

  @API @Positive
  Scenario: TC_API_09 - Create a new user account
    When I create a new account with name "API TestUser" and email "apinewuser123@test.com"
    Then the response status code should be 201
    And the response body responseCode should be 201
    And the response message should be "User created!"

  @API @Smoke @Positive
  Scenario: TC_API_10 - Get user detail by email
    When I send a GET request to "/api/getUserDetailByEmail" with email "s@email.com"
    Then the response status code should be 200
    And the response body responseCode should be 200
    And the user name should not be empty