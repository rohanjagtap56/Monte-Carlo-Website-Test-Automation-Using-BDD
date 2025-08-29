package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy(xpath="//*[@id=\"shopify-section-sections--24442057392416__header\"]/store-header/div/div/nav/desktop-navigation/ul/li[1]/a")
	private WebElement Men;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void clickMen() {
		Men.click();
	}

}
