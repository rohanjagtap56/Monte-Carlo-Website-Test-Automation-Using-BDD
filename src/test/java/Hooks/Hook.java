package Hooks;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericLibraries.ReadingDataPropertyFile;
import genericLibraries.ScreenshotUtilities;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hook {

	public static WebDriver driver;
	
	ReadingDataPropertyFile data = new ReadingDataPropertyFile();
	
	@Before
	public void openApplication() throws IOException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(data.getData("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@After
	public void closeApplication(Scenario scenario) throws IOException {
		
		if (scenario.isFailed()) {
			ScreenshotUtilities.getScreenshot(driver, scenario.getName());
        }

		driver.quit();
	}

	
}
