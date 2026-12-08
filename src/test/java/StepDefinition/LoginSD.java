package StepDefinition;

import Pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.asserts.SoftAssert;

public class LoginSD {
    WebDriver driver = null;
    SoftAssert soft;
    LoginPage loginPage;

    @Before("@Login")
    public void browser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-blink-features=AutomationControlled");
        driver = new ChromeDriver(options);
    }

    @Given("user navigate to login page")
    public void openBrowser() throws InterruptedException {
        driver.manage().window().maximize();
        driver.navigate().to("https://demo.nopcommerce.com/login");
        Thread.sleep(3000);
        soft = new SoftAssert();
        Thread.sleep(3000);
        loginPage = new LoginPage(driver);
    }

    @When("user enter \"leqaahani@example.com\" and \"123456\"")
    public void enterValidData() throws InterruptedException {
        loginPage.LoginSteps("leqaahani@example.com", "123456");
        Thread.sleep(1000);
    }

    @When("user enter \"user@examples.com\" and \"123456\"")
    public void enterInvalidData() throws InterruptedException {
        loginPage.LoginSteps("user@examples.com", "123456");
        Thread.sleep(1000);
    }

    @And("User click on login button")
    public void clickLoginButton() throws InterruptedException {
        loginPage.loginBtn().click();
        Thread.sleep(1000);
    }

    @Then("User could login successfully and navigate to home page")
    public void loginSuccessfully() {
        String expectedURL = "https://demo.nopcommerce.com/";
        String actualURL = driver.getCurrentUrl();
        soft.assertEquals(actualURL, expectedURL, "First Assertion: Home page URL");

        boolean logoutDisplayed = loginPage.logoutEle().isDisplayed();
        soft.assertTrue(logoutDisplayed, "Second Assertion: Log out link is displayed");

        soft.assertAll();
    }

    @Then("User couldn't login successfully")
    public void loginUnsuccessfully() {
        String expectedMsg = "Login was unsuccessful.";
        String actualMsg = loginPage.errorMsgEle().getText();
        soft.assertTrue(actualMsg.contains(expectedMsg), "First Assertion: Error message");

        soft.assertTrue(driver.getCurrentUrl().contains("/login"), "Second Assertion: Remains on login page");

        soft.assertAll();
    }

    @After("@Login")
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();

    }
}

