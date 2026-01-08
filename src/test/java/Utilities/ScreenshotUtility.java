package Utilities;

import TestBase1.BaseClassSetup;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtility{
    public static String captureScreenshot(WebDriver driver, String testName) throws IOException {
    String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
    String filePath="/home/policyx/Policyx-Health/Screenshots";
        File target=new File(filePath);
        if (!target.exists()) {
            target.mkdir();
        }
    File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
    String targetFile = filePath + "/" + testName + "_" + timestamp + ".png";

    FileUtils.copyFile(src, new File(targetFile));
    return targetFile;
}
}
