package stepdefs;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import utils.ConfigReader;
import utils.DriverManager;

import java.util.Properties;

public class CartSteps {
    ConfigReader cr = new ConfigReader();
    Properties prop = cr.init_prop();

    HomePage hp = new HomePage(DriverManager.getDriver());
    ProductPage pp = new ProductPage(DriverManager.getDriver());
    CartPage cp = new CartPage(DriverManager.getDriver());

    @When("Go to product detail page")
    public void go_to_product_detail_page() {
        cp.clickViewProduct();
    }

    @When("Set quantity to {string}")
    public void set_quantity_to(String string) {
        cp.setQuantity(string);

    }

    @When("click add to cart on product")
    public void click_add_to_cart_on_product() {
        cp.clickAddToCart();
    }

    @When("navigates to view cart")
    @When("the user navigates to cart")
    public void navigates_to_view_cart() {
        cp.viewCart();
    }

    @Then("Cart shows product with quantity {string}. Price and total correct")
    public void cart_shows_product_with_quantity_price_and_total_correct(String string) {
        cp.checkQuantity(string);
    }


    @When("Click X button on a product row")
    public void click_x_button_on_a_product_row() {
        cp.removeProductFromCart();
    }

    @Then("Product removed. Cart updates. Empty cart message if last item.")
    public void product_removed_cart_updates_empty_cart_message_if_last_item() {
        cp.checkCart();

    }


}
