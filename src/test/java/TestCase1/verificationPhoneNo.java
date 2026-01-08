package TestCase1;

import PageObject1.VerifiedMobileNumber;
import TestBase1.BaseClassSetup;
import org.testng.annotations.Test;

public class verificationPhoneNo extends BaseClassSetup {
    @Test
    public void mobile_otp() throws InterruptedException {
        VerifiedMobileNumber phone_no = new VerifiedMobileNumber(driver);
        phone_no.phone_no_sent();
        phone_no.setOtp_button();
      //  phone_no.otp1a();
      //  phone_no.otp2a();
      //  phone_no.otp3a();
      //  phone_no.otp4a();
        if(phone_no.setVerified_otp()){

        }

    }
}
