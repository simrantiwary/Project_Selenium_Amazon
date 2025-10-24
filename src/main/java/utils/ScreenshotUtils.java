package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {
    // driver retrieval - expects test classes to expose driver via a known method:
    // Example: tests extend base.BaseTest which has protected WebDriver driver;
    // Here we will use reflection to get driver field from test instance objectName (simple approach).

    public static String capture(String instanceName, String testName) {
        try {
            // The instanceName passed is the fully qualified class name of the test instance
            // Instead, better approach from listener: get driver from result.getInstance() via reflection.
            // To keep this util generic, the listener shown earlier can call this method with driver directly.
            throw new UnsupportedOperationException("Use capture(WebDriver driver, String testName)");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Preferred method signature:
    public static String capture(WebDriver driver, String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String destPath = "target/screenshots/" + testName + "_" + timestamp + ".png";
            File dest = new File(destPath);
            FileUtils.copyFile(src, dest);
            return dest.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
