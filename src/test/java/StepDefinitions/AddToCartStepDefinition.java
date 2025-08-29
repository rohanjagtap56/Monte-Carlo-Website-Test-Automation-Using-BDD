package StepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.junit.Assert;

import Pages.HomePage;
import Pages.ItemPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCartStepDefinition {

    WebDriver driver = Hooks.Hook.driver;
    HomePage homePage = new HomePage(driver);
    ItemPage itemPage = new ItemPage(driver);

    @When("User clicks on Mens Navigation and selects a product")
    public void user_clicks_on_mens_navigation_and_selects_a_product() {
        homePage.clickMen();
        driver.findElement(By.xpath("//product-item[1]//a[contains(@class,'aspect-ratio')]")).click();
    }

    @When("clicks on add to bag option")
    public void clicks_on_add_to_bag_option() throws InterruptedException {
        itemPage.clickAddToCartButton();
        Thread.sleep(6000);
    }

    @Then("The cart should contain the item")
    public void the_cart_should_contain_the_item() {
        itemPage.clickCloseCartButton();
        itemPage.clickCartButton();

        boolean isCartEmpty = !driver.findElements(By.xpath("//p[text()='Your cart is empty']")).isEmpty();
        Assert.assertFalse(isCartEmpty);
    }

    @Then("The cart should be empty")
    public void the_cart_should_be_empty() {
        itemPage.clickCartButton();

        boolean isCartEmpty = !driver.findElements(By.xpath("//p[text()='Your cart is empty']")).isEmpty();
        Assert.assertTrue(isCartEmpty);
    }
}
