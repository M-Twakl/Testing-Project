package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class AddToCartPage {
    WebDriver driver = null;

    public AddToCartPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement homeAddToCartBtn() {
        return driver.findElement(By.cssSelector(".product-item[data-productid='1'] .product-box-add-to-cart-button"));
    }

    public WebElement processorSelect() {
        return driver.findElement(By.id("product_attribute_1"));
    }

    public WebElement ramSelect() {
        return driver.findElement(By.id("product_attribute_2"));
    }

    public WebElement hdd320GbRadio() {
        return driver.findElement(By.id("product_attribute_3_6"));
    }

    public WebElement confirmAddToCartBtn() {
        return driver.findElement(By.id("add-to-cart-button-1"));
    }

    public WebElement notificationMsgEle() {
        return driver.findElement(By.cssSelector("#bar-notification .content"));
    }

    public WebElement cartQtyEle() {
        return driver.findElement(By.cssSelector("span.cart-qty"));
    }

    public void selectProductFeatures() {
        new Select(processorSelect()).selectByValue("2");
        new Select(ramSelect()).selectByValue("3");
        hdd320GbRadio().click();
    }
}

