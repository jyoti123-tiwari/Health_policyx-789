package Utilities;

import TestBase1.BaseClassSetup;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ScreenShotListner extends BaseClassSetup implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        try {
            ScreenshotUtility.captureScreenshot(driver, result.getName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
