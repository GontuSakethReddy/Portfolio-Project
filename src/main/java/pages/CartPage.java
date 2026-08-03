package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class CartPage {

    WebDriver driver;
    @FindBy (xpath = "//a[@href='/product_details/1']")
    WebElement viewProductBtn;

    @FindBy (xpath = "//input[@name='quantity']")
    WebElement quantityInput;

    @FindBy (xpath = "//button[@class='btn btn-default cart']")
    WebElement addToCartBtn;

    @FindBy (xpath = "//a[@href='/view_cart']")
    WebElement cartBtn;

    @FindBy (xpath = "//button[@class='disabled']")
    WebElement quantity;

    @FindBy ( xpath = "//tbody//tr")
    List<WebElement> productsInCart;

//    @FindBy (xpath = "//tr[@id='product-1']")
//    WebElement productInCart;

    @FindBy (xpath = "//a[@class='cart_quantity_delete']")
    WebElement removeProductFromCartBtn;

    @FindBy ( xpath = "//span[@id='empty_cart']//p")
    WebElement emptyCart;

    public CartPage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public void clickViewProduct()
    {
        viewProductBtn.click();
    }

    public void setQuantity(String qunat)
    {
        quantityInput.clear();
        quantityInput.sendKeys(qunat);
    }

    public void clickAddToCart()
    {
        addToCartBtn.click();
    }

    public void viewCart()
    {
        cartBtn.click();
        cartBtn.click();
    }

    public void checkQuantity(String quant)
    {
        String quantInCart = quantity.getText();
        Assert.assertEquals(quantInCart, quant, "Difference in quantity found");
    }

    public void removeProductFromCart()
    {
        int count = productsInCart.size();
        Assert.assertFalse(productsInCart.isEmpty(), "No products found in the cart");
        productsInCart.get(0).findElement(By.xpath(".//a[@class='cart_quantity_delete']")).click();
    }

    public void checkCart()
    {
        Assert.assertTrue(productsInCart.size() > 0, "Product is not removed even after clicking remove button");
        if(productsInCart.isEmpty())
        {
            Assert.assertTrue(emptyCart.isDisplayed(),"Cart Empty msg is not visible after removing last item");
        }
    }






}
