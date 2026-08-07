package stepdefs;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;

public class ApiSteps {
    private Response response;
    private static final String BASE_URL = "https://automationexercise.com";

    // ── GET requests ──

    @When("I send a GET request to {string}")
    public void sendGetRequest(String endpoint) {
        response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .when()
                .get(endpoint);
    }

    @When("I send a GET request to {string} with email {string}")
    public void sendGetRequestWithEmail(String endpoint, String email) {
        response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .queryParam("email", email)
                .when()
                .get(endpoint);
    }

    // ── POST requests ──

    @When("I send a POST request to {string} with no body")
    public void sendPostRequestNoBody(String endpoint) {
        response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .when()
                .post(endpoint);
    }

    @When("I send a POST request to {string} with param {string} as {string}")
    public void sendPostRequestWithParam(String endpoint, String paramName, String paramValue) {
        response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .formParam(paramName, paramValue)
                .when()
                .post(endpoint);
    }

    @When("I send a POST request to {string} with email {string} and password {string}")
    public void sendPostRequestWithEmailAndPassword(String endpoint, String email, String password) {
        response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .post(endpoint);
    }

    @When("I create a new account with name {string} and email {string}")
    public void createNewAccount(String name, String email) {
        response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .formParam("name", name)
                .formParam("email", email)
                .formParam("password", "Test@1234")
                .formParam("title", "Mr")
                .formParam("birth_date", "10")
                .formParam("birth_month", "5")
                .formParam("birth_year", "1995")
                .formParam("firstname", "API")
                .formParam("lastname", "User")
                .formParam("company", "TestCo")
                .formParam("address1", "123 Test Street")
                .formParam("country", "India")
                .formParam("zipcode", "500001")
                .formParam("state", "Telangana")
                .formParam("city", "Hyderabad")
                .formParam("mobile_number", "9999999999")
                .when()
                .post("/api/createAccount");
    }

    // ── Assertions ──

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int expectedCode) {
        Assert.assertEquals(response.getStatusCode(), expectedCode,
                "Status code mismatch. Response: " + response.asString());
    }

    @Then("the response body responseCode should be {int}")
    public void verifyResponseCode(int expectedCode) {
        int actualCode = response.jsonPath().getInt("responseCode");
        Assert.assertEquals(actualCode, expectedCode,
                "Response body responseCode mismatch. Response: " + response.asString());
    }

    @Then("the response message should be {string}")
    public void verifyResponseMessage(String expectedMessage) {
        String actualMessage = response.jsonPath().getString("message");
        Assert.assertEquals(actualMessage, expectedMessage,
                "Response message mismatch. Response: " + response.asString());
    }

    @Then("the products list should not be empty")
    public void verifyProductsListNotEmpty() {
        int size = response.jsonPath().getList("products").size();
        Assert.assertTrue(size > 0, "Products list is empty. Response: " + response.asString());
    }

    @Then("the brands list should not be empty")
    public void verifyBrandsListNotEmpty() {
        int size = response.jsonPath().getList("brands").size();
        Assert.assertTrue(size > 0, "Brands list is empty. Response: " + response.asString());
    }

    @Then("the user name should not be empty")
    public void verifyUserNameNotEmpty() {
        String name = response.jsonPath().getString("user.name");
        Assert.assertNotNull(name, "User name is null. Response: " + response.asString());
        Assert.assertFalse(name.isEmpty(), "User name is empty.");
    }
}


