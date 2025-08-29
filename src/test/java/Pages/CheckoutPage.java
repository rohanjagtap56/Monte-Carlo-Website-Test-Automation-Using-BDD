package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CheckoutPage {
	
	@FindBy(id="email")
	private WebElement inputEmail;
	
	@FindBy(xpath = "(//*[@name='countryCode'])[1]")
	private WebElement selectCountry;
	
	@FindBy(xpath = "(//*[@name='firstName'])[1]")
	private WebElement inputFirstName;
	
	@FindBy(xpath = "(//*[@name='lastName'])[1]")
	private WebElement inputLastName;
	
	@FindBy(xpath = "(//*[@name='address1'])[1]")
	private WebElement inputAddress;
	
	@FindBy(xpath = "(//*[@name='city'])[1]")
	private WebElement inputCity;
	
	@FindBy(xpath = "(//*[@name='zone'])[1]")
	private WebElement selectState;
	
	@FindBy(xpath = "(//*[@name='postalCode'])[1]")
	private WebElement inputPincode;
	
	@FindBy(xpath = "(//*[@name='phone'])[1]")
	private WebElement inputPhone;
	
	@FindBy(id = "checkout-pay-button")
	private WebElement payButton;
	
	public CheckoutPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void inputEmail(String email) {
		inputEmail.sendKeys(email);
	}
	
	public void selectCountry(String country) {
		Select select = new Select(selectCountry);
		select.selectByVisibleText(country);
	}
	
	public void inputFirstName(String firstName) {
		inputFirstName.sendKeys(firstName);
	}
	
	public void inputLastName(String lastName) {
		inputLastName.sendKeys(lastName);
	}
	
	public void inputAddress(String address) {
		inputAddress.sendKeys(address);
	}
	
	public void inputCity(String city) {
		inputCity.sendKeys(city);
	}
	
	public void selectState(String state) {
		Select select = new Select(selectState);
		select.selectByVisibleText(state);
	}
	
	public void inputPincode(String pincode) {
		inputPincode.sendKeys(pincode);
	}
	
	public void inputPhone(String phone) {
		inputPhone.sendKeys(phone);
	}
	
	public void clickPayButton() {
		payButton.click();;
	}
	
	

}
