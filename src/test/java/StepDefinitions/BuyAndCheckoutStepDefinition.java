package StepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.junit.Assert;

import Pages.CheckoutPage;
import Pages.HomePage;
import Pages.ItemPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BuyAndCheckoutStepDefinition {

    WebDriver driver = Hooks.Hook.driver;
    HomePage homePage = new HomePage(driver);
    ItemPage itemPage = new ItemPage(driver);
    CheckoutPage checkoutPage = new CheckoutPage(driver);

    @Given("User is on the Item buy Page")
    public void user_is_not_the_item_buy_page() {
        homePage.clickMen();
        driver.findElement(By.xpath("//product-item[1]//a[contains(@class,'aspect-ratio')]")).click();
    }

    @When("User Click on Buy it now")
    public void user_click_on_buy_it_now() {
        itemPage.clickBuyItNowButton();
    }

    @When("User Enter Details in the form")
    public void user_enter_details_in_the_form() throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        checkoutPage.inputEmail("rahul@gmail.com");
        checkoutPage.inputFirstName("Rahul");
        checkoutPage.inputLastName("Sharma");
        checkoutPage.inputAddress("Dadar, Dist-Mumbai");
        checkoutPage.inputCity("Mumbai");
        checkoutPage.selectState("Maharashtra");
        checkoutPage.inputPincode("411028");
        checkoutPage.inputPhone("9420166851");
        Thread.sleep(3000);
    }

    @Then("User clicks Pay now")
    public void user_clicks_pay_now() {
        checkoutPage.clickPayButton();
    }

    @When("User does not enter any details")
    public void user_does_not_enter_any_details() {
        // No input actions — skipping all fields
    }

    @Then("Error messages should be displayed for all required fields")
    public void error_messages_should_be_displayed_for_all_required_fields() throws InterruptedException {
        checkoutPage.clickPayButton();
        Thread.sleep(3000);

        Assert.assertFalse(driver.findElements(By.id("error-for-email")).isEmpty());
        Assert.assertFalse(driver.findElements(By.id("error-for-TextField0")).isEmpty());
        Assert.assertFalse(driver.findElements(By.id("error-for-TextField1")).isEmpty());
        Assert.assertFalse(driver.findElements(By.id("error-for-shipping-address1")).isEmpty());
        Assert.assertFalse(driver.findElements(By.id("error-for-TextField3")).isEmpty());
        Assert.assertFalse(driver.findElements(By.id("error-for-TextField4")).isEmpty());
        Assert.assertFalse(driver.findElements(By.id("error-for-TextField5")).isEmpty());
    }
}
