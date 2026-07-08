package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class test {

    public static void main(String [] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();

//        driver.get("https://testpages.eviltester.com/challenges/locators/hard-selectors/");
//        Thread.sleep(3000);
//        WebElement ele = driver.findElement(By.xpath("//button[@id ='select me by id']"));
//
////        JavascriptExecutor js = (JavascriptExecutor) driver;
////        js.executeScript("arguments[0].scrollIntoView();", ele);
////        js.executeScript("arguments[0].click();", ele);
////        //ele.click();
//
//        Actions act = new Actions(driver);
//        act.click(ele).perform();


        driver.get("https://automationexercise.com/view_cart");
        System.out.println(driver.findElement(By.xpath("https://automationexercise.com/view_cart")).getText());













//        driver.get("https://www.testmuai.com/selenium-playground/select-dropdown-demo/");

//        List<WebElement> lstWeb = new ArrayList<>();
//        lstWeb = driver.findElements(By.xpath("//select[@id='select-demo']/option"));
//
//        List<String> lstStr = new ArrayList<>();
//        for (WebElement x : lstWeb)
//        {
//            lstStr.add(x.getText().trim());
//        }
//
//        for(String x : lstStr)
//        {
//
//        }
    }

}
