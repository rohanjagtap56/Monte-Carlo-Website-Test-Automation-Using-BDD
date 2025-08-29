package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ItemPage {
	
	@FindBy(xpath="//span[@class='atc-basket']")
	private WebElement addToCartButton;
	
	@FindBy(xpath="//button[text()='Buy it now']")
	private WebElement buyItNowButton;
	
	@FindBy(xpath="(//button[@type='button' and @data-action='close'])[1]")
	private WebElement closeCartButton;
	
	@FindBy(xpath="(//a[@href='/cart'])[2]")
	private WebElement cartButton;
	
	public ItemPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void clickAddToCartButton() {
		addToCartButton.click();
	}
	
	public void clickBuyItNowButton() {
		buyItNowButton.click();
	}
	
	public void clickCloseCartButton() {
		closeCartButton.click();
	}
	
	public void clickCartButton() {
		cartButton.click();
	}
}
