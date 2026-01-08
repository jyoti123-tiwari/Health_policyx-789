package PageObject1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class VerifiedMobileNumber extends BasePage {

    public VerifiedMobileNumber(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "(//input[@id='pfj_phone_number_or_lid'])")
       WebElement phone_no;
    @FindBy(xpath = "(//button[@id='step1_submit'])")
    WebElement otp_button;

    @FindBy(xpath ="//button[@id='veriy_otp']")
    WebElement verified_otp;

    public void phone_no_sent(){phone_no.sendKeys("8810343091");}

    public void setOtp_button()  {otp_button.click();
    }
       // public void otp1a(){otp1.sendKeys("1");}
   // public void otp2a(){otp2.sendKeys("2");}
  //  public void otp3a(){otp3.sendKeys("3");}
   // public void otp4a(){otp4.sendKeys("4");}
    public boolean setVerified_otp() throws InterruptedException {
       Thread.sleep(10000);
        verified_otp.click();
         return false;
    }
    }

