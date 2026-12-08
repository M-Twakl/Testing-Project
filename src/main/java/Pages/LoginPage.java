package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    WebDriver driver = null;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement emailEle() {
        return driver.findElement(By.id("Email"));
    }

    public WebElement passwordEle() {
        return driver.findElement(By.id("Password"));
    }

    public WebElement loginBtn() {
        return driver.findElement(By.cssSelector("button.login-button"));
    }

    public WebElement logoutEle() {
        return driver.findElement(By.cssSelector("a.ico-logout"));
    }

    public WebElement errorMsgEle() {
        return driver.findElement(By.cssSelector(".message-error.validation-summary-errors"));
    }

    public void LoginSteps(String email, String password) {
        emailEle().sendKeys(email);
        passwordEle().sendKeys(password);
    }
}

