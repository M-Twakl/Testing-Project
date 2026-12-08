package StepDefinition;

import Pages.ResetPage;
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

public class ResetSD {
    WebDriver driver = null;
    SoftAssert soft;
    ResetPage resetPage;

    @Before("@Reset")
    public void browser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-blink-features=AutomationControlled");
        driver = new ChromeDriver(options);
    }

    @Given("user open login page for reset")
    public void openBrowser() throws InterruptedException {
        driver.manage().window().maximize();
        driver.navigate().to("https://demo.nopcommerce.com/login");
        Thread.sleep(3000);
        soft = new SoftAssert();
        Thread.sleep(3000);
        resetPage = new ResetPage(driver);
    }

    @When("user click on forgetPassword")
    public void clickForgotPassword() throws InterruptedException {
        resetPage.forgotPasswordLink().click();
        Thread.sleep(2000);
    }

    @Then("^user navigate to forgetPage and enter his email \"(.*)\"$")
    public void enterEmailForReset(String email) {
        resetPage.emailEle().sendKeys(email);
    }

    @And("user click on Recovery Button")
    public void clickRecoverButton() throws InterruptedException {
        resetPage.recoverBtn().click();
        Thread.sleep(2000);
    }

    @And("password will be reset")
    public void resetSuccess() {
        String expectedMsg = "Email with instructions has been sent to you.";
        String actualMsg = resetPage.notificationMsgEle().getText();
        soft.assertTrue(actualMsg.contains(expectedMsg), "First Assertion: Reset success message");

        soft.assertTrue(driver.getCurrentUrl().contains("/passwordrecovery"), "Second Assertion: On password recovery page");

        soft.assertAll();
    }

    @And("password will not be reset")
    public void resetFailure() {
        String expectedMsg = "Email not found.";
        String actualMsg = resetPage.notificationMsgEle().getText();
        soft.assertTrue(actualMsg.contains(expectedMsg), "First Assertion: Email not found message");

        soft.assertTrue(driver.getCurrentUrl().contains("/passwordrecovery"), "Second Assertion: On password recovery page");

        soft.assertAll();
    }

    @After("@Reset")
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}

