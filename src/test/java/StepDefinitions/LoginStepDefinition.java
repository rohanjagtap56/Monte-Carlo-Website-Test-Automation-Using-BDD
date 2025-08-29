package StepDefinitions;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Pages.LoginPage;
import genericLibraries.ReadingDataPropertyFile;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinition {
	
	WebDriver driver = Hooks.Hook.driver;
	ReadingDataPropertyFile data = new ReadingDataPropertyFile();
	LoginPage loginPage = new LoginPage(driver);

	@Given("the user is on the login page")
	public void the_user_is_on_the_login_page() {
		driver.findElement(By.xpath("//*[@id=\"shopify-section-sections--24442057392416__header\"]/div/div/div/div/div/ul/li[2]/a/span[2]")).click();
	}

	@When("the user enters a valid username and password")
	public void the_user_enters_a_valid_username_and_password() throws IOException {
	    loginPage.emailAddressTextBox(data.getData("email"));
	    loginPage.passwordTextBox(data.getData("password"));
	}

	@When("clicks on the login button")
	public void clicks_on_the_login_button() {
	    loginPage.loginbutton();
	}

	@Then("the user should be redirected to the main page")
	public void the_user_should_be_redirected_to_the_main_page() {
		driver.findElement(By.xpath("//a[@class='hello_']")).click();
	}
	
	
}
