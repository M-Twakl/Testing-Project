package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ResetPage {
    WebDriver driver = null;

    public ResetPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement forgotPasswordLink() {
        return driver.findElement(By.cssSelector(".forgot-password a"));
    }

    public WebElement emailEle() {
        return driver.findElement(By.id("Email"));
    }

    public WebElement recoverBtn() {
        return driver.findElement(By.name("send-email"));
    }

    public WebElement notificationMsgEle() {
        return driver.findElement(By.cssSelector("#bar-notification .content"));
    }
}

