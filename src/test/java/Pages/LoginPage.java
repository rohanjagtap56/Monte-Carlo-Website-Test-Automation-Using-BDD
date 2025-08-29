package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(xpath="//*[@id=\"customer[email]\"]")
	private WebElement email;
	
	@FindBy(xpath="//*[@id=\"customer[password]\"]")
	private WebElement password;
	
	@FindBy(xpath="//*[@id=\"customer_login\"]/div[1]/button/span[1]")
	private WebElement login;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void emailAddressTextBox(String mail) {
		email.sendKeys(mail);
	}
	
	public void passwordTextBox(String pwd) {
		password.sendKeys(pwd);
	}
	
	public void loginbutton() {
		login.click();
	}

}
