package utils;

import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    public static void capture(WebDriver driver , String testName) throws IOException
    {
    	File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String timeStamp = new SimpleDateFormat("YYYYMMDD_HHMMSS").format(new Date());
		File dest = new File("Screenshots/"+"_"+timeStamp+"_"+".png");
		FileUtils.copyFile(src , dest);
		System.out.println("Screenshot Captured" +dest.getAbsolutePath());
    }
}
