package TestBase1;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.SimpleTimeZone;

public class BaseClassSetup
{
    public static WebDriver driver;
    public Logger logger;
@BeforeClass
public void setDriver(){
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--headless=new");
    options.addArguments("--no-sandbox");
    options.addArguments("--disable-dev-shm-usage");
    options.addArguments("--remote-allow-origins=*");
    options.setBinary("/usr/bin/google-chrome");

    driver = new ChromeDriver(options);


    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
    driver.get("https://uat.policyx.com/health-insurance/buynow/product-cart.php");
    // driver.manage().window().maximize();
    logger= LogManager.getLogger(this.getClass());
}

    @AfterSuite
    public void teardown(){
        if(driver != null){
            driver.quit();
        }

    }
/*public String captureScreenshot(String tname) throws IOException {

        // ✅ 1. Create timestamp
    String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

        // ✅ 2. Take screenshot
    File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // ✅ 3. Ensure folder exists
    String folderPath = "/home/policyx/Policyx-Health/Screenshots/";
    File folder = new File(folderPath);
    if (!folder.exists()) {
        folder.mkdirs();  // ✅ Create folder automatically
    }

        // ✅ 4. Create target file path
    String targetFilePath = folderPath + tname + "_" + timeStamp + ".png";
    File targetFile = new File(targetFilePath);

        // ✅ 5. Use FileUtils copy (renameTo FAILS many times)
    FileUtils.copyFile(sourceFile, targetFile);

    return targetFilePath;
    }*/




}
