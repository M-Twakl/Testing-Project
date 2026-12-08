package StepDefinition;

import Pages.AddToCartPage;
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

public class AddToShoppingCartSD {
    WebDriver driver = null;
    SoftAssert soft;
    AddToCartPage addToCartPage;

    @Before("@AddToCart")
    public void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-blink-features=AutomationControlled");
        driver = new ChromeDriver(options);
    }

    @Given("user open the home page")
    public void openHomePage() throws InterruptedException {
        driver.manage().window().maximize();
        driver.navigate().to("https://demo.nopcommerce.com/");
        Thread.sleep(3000);
        soft = new SoftAssert();
        Thread.sleep(3000);
        addToCartPage = new AddToCartPage(driver);
    }

    @When("user click on the add to cart button")
    public void clickHomeAddToCartButton() throws InterruptedException {
        addToCartPage.homeAddToCartBtn().click();
        Thread.sleep(2000);
    }

    @And("choose the specified features of the product")
    public void chooseProductFeatures() throws InterruptedException {
        addToCartPage.selectProductFeatures();
        Thread.sleep(2000);
    }

    @And("confirm adding to shopping cart")
    public void confirmAddToCart() throws InterruptedException {
        addToCartPage.confirmAddToCartBtn().click();
        Thread.sleep(2000);
    }

    @Then("The product added successfully to shopping cart")
    public void productAddedSuccessfully() {
        String expectedMsg = "The product has been added to your shopping cart";
        String actualMsg = addToCartPage.notificationMsgEle().getText();
        soft.assertTrue(actualMsg.contains(expectedMsg), "First Assertion: Success notification message");

        String actualQty = addToCartPage.cartQtyEle().getText();
        soft.assertEquals(actualQty, "(1)", "Second Assertion: Cart quantity updated to (1)");

        soft.assertAll();
    }

    @Then("error message is displayed for missing product features")
    public void missingFeaturesError() {
        String actualMsg = addToCartPage.notificationMsgEle().getText();
        soft.assertTrue(actualMsg.contains("Please select RAM"), "First Assertion: Missing RAM message");

        String actualQty = addToCartPage.cartQtyEle().getText();
        soft.assertEquals(actualQty, "(0)", "Second Assertion: Cart quantity remains (0)");

        soft.assertAll();
    }

    @After("@AddToCart")
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}

