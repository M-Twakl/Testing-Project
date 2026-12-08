package StepDefinition;

import Pages.RegisterPage;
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

public class RegisterSD {
    WebDriver driver = null;
    SoftAssert soft;
    RegisterPage registerPage;

    @Before("@Register")
    public void browser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-blink-features=AutomationControlled");
        driver = new ChromeDriver(options);
    }

    @Given("User go to register page")
    public void openBrowser() throws InterruptedException {
        driver.manage().window().maximize();
        driver.navigate().to("https://demo.nopcommerce.com/register");
        Thread.sleep(3000);
        soft = new SoftAssert();
        Thread.sleep(3000);
        registerPage = new RegisterPage(driver);
    }

    @When("User select the type of gender")
    public void selectGender() {
        registerPage.genderMaleEle().click();
    }

    @And("User enter the first and last name")
    public void enterFirstAndLastName() throws InterruptedException {
        registerPage.enterNames("Mohamed", "Twakl");
        Thread.sleep(2000);
    }

    @And("User enter the email")
    public void enterEmail() throws InterruptedException {
        String uniqueEmail = "user" + System.currentTimeMillis() + "@example.com";
        registerPage.emailEle().sendKeys(uniqueEmail);
        Thread.sleep(2000);
    }

    @And("User enter and confirm the password")
    public void enterValidPasswords() throws InterruptedException {
        registerPage.enterPasswords("123456", "123456");
        Thread.sleep(2000);
    }

    @And("User enter mismatched password and confirm password")
    public void enterMismatchedPasswords() throws InterruptedException {
        registerPage.enterPasswords("123456", "654321");
        Thread.sleep(2000);
    }

    @And("User click on register button")
    public void clickRegisterButton() throws InterruptedException {
        registerPage.registerBtn().click();
        Thread.sleep(2000);
    }

    @Then("success message is displayed")
    public void registrationSuccess() {
        String expectedMsg = "Your registration completed";
        String actualMsg = registerPage.successMsgEle().getText();
        soft.assertTrue(actualMsg.contains(expectedMsg), "First Assertion: Success message");

        soft.assertTrue(driver.getCurrentUrl().contains("/registerresult"), "Second Assertion: Register result URL");

        soft.assertAll();
    }

    @Then("registration error message is displayed")
    public void registrationFailure() {
        String expectedMsg = "The password and confirmation password do not match.";
        String actualMsg = registerPage.confirmPasswordErrorEle().getText();
        soft.assertTrue(actualMsg.contains(expectedMsg), "First Assertion: Mismatched password error");

        soft.assertTrue(driver.getCurrentUrl().contains("/register"), "Second Assertion: Remains on register page");

        soft.assertAll();
    }

    @After("@Register")
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}

