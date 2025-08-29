package genericLibraries;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

public class WebDriverUtilities {

    private WebDriver driver;

    public WebDriverUtilities(WebDriver driver) {
        this.driver = driver;
    }

    // Click an element
    public void click(WebElement element) {
        element.click();
    }

    // Send text to an input field
    public void sendKeys(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }

    // Get text from an element
    public String getText(WebElement element) {
        return element.getText();
    }

    // Get attribute value
    public String getAttribute(WebElement element, String attribute) {
        return element.getAttribute(attribute);
    }

    // Select dropdown by visible text
    public void selectByVisibleText(WebElement dropdown, String text) {
        Select select = new Select(dropdown);
        select.selectByVisibleText(text);
    }

    // Select dropdown by value
    public void selectByValue(WebElement dropdown, String value) {
        Select select = new Select(dropdown);
        select.selectByValue(value);
    }

    // Select dropdown by index
    public void selectByIndex(WebElement dropdown, int index) {
        Select select = new Select(dropdown);
        select.selectByIndex(index);
    }

    // Hover over an element
    public void hover(WebElement element) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    // Double click an element
    public void doubleClick(WebElement element) {
        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();
    }

    // Right click an element
    public void rightClick(WebElement element) {
        Actions actions = new Actions(driver);
        actions.contextClick(element).perform();
    }

    // Drag and drop
    public void dragAndDrop(WebElement source, WebElement target) {
        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, target).perform();
    }

    // Scroll to element
    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // Scroll by pixels
    public void scrollBy(int x, int y) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(" + x + "," + y + ")");
    }

    // Wait until element is visible
    public void waitForVisibility(WebElement element, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    // Wait until element is clickable
    public void waitForClickability(WebElement element, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    // Check if element is present
    public boolean isElementPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    // Accept alert
    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }

    // Dismiss alert
    public void dismissAlert() {
        driver.switchTo().alert().dismiss();
    }

    // Get alert text
    public String getAlertText() {
        return driver.switchTo().alert().getText();
    }

    // Switch to frame by index
    public void switchToFrame(int index) {
        driver.switchTo().frame(index);
    }

    // Switch to frame by name or ID
    public void switchToFrame(String nameOrId) {
        driver.switchTo().frame(nameOrId);
    }

    // Switch to frame by WebElement
    public void switchToFrame(WebElement frameElement) {
        driver.switchTo().frame(frameElement);
    }

    // Switch back to default content
    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    // Maximize browser window
    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    // Set implicit wait
    public void setImplicitWait(int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    // Navigate to URL
    public void navigateTo(String url) {
        driver.get(url);
    }

    // Refresh page
    public void refreshPage() {
        driver.navigate().refresh();
    }

    // Close browser
    public void closeBrowser() {
        driver.quit();
    }
}

