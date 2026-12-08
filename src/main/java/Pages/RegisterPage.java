package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegisterPage {
    WebDriver driver = null;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement genderMaleEle() {
        return driver.findElement(By.id("gender-male"));
    }

    public WebElement genderFemaleEle() {
        return driver.findElement(By.id("gender-female"));
    }

    public WebElement firstNameEle() {
        return driver.findElement(By.id("FirstName"));
    }

    public WebElement lastNameEle() {
        return driver.findElement(By.id("LastName"));
    }

    public WebElement emailEle() {
        return driver.findElement(By.id("Email"));
    }

    public WebElement passwordEle() {
        return driver.findElement(By.id("Password"));
    }

    public WebElement confirmPasswordEle() {
        return driver.findElement(By.id("ConfirmPassword"));
    }

    public WebElement registerBtn() {
        return driver.findElement(By.id("register-button"));
    }

    public WebElement successMsgEle() {
        return driver.findElement(By.cssSelector("div.result"));
    }

    public WebElement confirmPasswordErrorEle() {
        return driver.findElement(By.cssSelector("span[data-valmsg-for='ConfirmPassword']"));
    }

    public void enterNames(String firstName, String lastName) {
        firstNameEle().sendKeys(firstName);
        lastNameEle().sendKeys(lastName);
    }

    public void enterPasswords(String password, String confirmPassword) {
        passwordEle().sendKeys(password);
        confirmPasswordEle().sendKeys(confirmPassword);
    }
}

