package genericLibraries;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtilities {

    public static void getScreenshot(WebDriver driver, String scenarioName) throws IOException {
        // Create timestamp for uniqueness
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        // Clean scenario name for file naming
        String fileName = scenarioName.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";

        // Define destination folder and file
        File destFile = new File("target/ScreenshotOfFailedTestCases/" + fileName);

        // Create folder if it doesn't exist
        File folder = destFile.getParentFile();
        if (!folder.exists()) {
            folder.mkdirs();
        }

        // Take screenshot and save
        TakesScreenshot ts = (TakesScreenshot) driver;
        File srcFile = ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcFile, destFile);

//        System.out.println("Screenshot saved at: " + destFile.getAbsolutePath());
    }
}
