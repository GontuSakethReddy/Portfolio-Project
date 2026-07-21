package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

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





}
