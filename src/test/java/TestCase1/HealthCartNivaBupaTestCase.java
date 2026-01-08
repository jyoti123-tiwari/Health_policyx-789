package TestCase1;

import PageObject1.HealthCartNivaBupa;
import PageObject1.StarProposalForm;
import PageObject1.VerifiedMobileNumber;
import TestBase1.BaseClassSetup;
import Utilities.DataProviderClass;
import org.testng.annotations.Test;

import static java.lang.Thread.sleep;

public class HealthCartNivaBupaTestCase extends BaseClassSetup {

 @Test
 public void verifyAndAddToCart() throws InterruptedException {
  // Step 1: Mobile Number + OTP

  VerifiedMobileNumber phone_no = new VerifiedMobileNumber(driver);
  phone_no.phone_no_sent();
  phone_no.setOtp_button();
  //phone_no.otp1a();
 // phone_no.otp2a();
 // phone_no.otp3a();
 // phone_no.otp4a();
  phone_no.setVerified_otp();

  // Step 2: Add Product to Cart
  }
  @Test(dependsOnMethods = "verifyAndAddToCart")
  public void addPolicyToCart() throws InterruptedException {
   HealthCartNivaBupa t1 = new HealthCartNivaBupa(driver);
   t1.setAddProduct();
   t1.set_name();
   t1.setEmail();
   t1.setProceed_first_step();

   t1.setSelect_company();
   t1.setSelect_plan();
   t1.setProceed_second_step();

   t1.setSelect_coverage();
   t1.setCd_day();
   t1.setCd_month();
   t1.setCd_year();
   t1.setProceed_third_step();

   t1.setCd_pincode();
   t1.setProceed_fourth_step();

   t1.setCd_sa();
   t1.setCd_tenure();

   t1.setProceed_fifth_step();

   t1.setProceed_last_step();
   t1.getAccept();
   t1.setFill_proposal();
  }
  @Test(dependsOnMethods = {"verifyAndAddToCart","addPolicyToCart"})
  public void starProposalDetails() throws InterruptedException {
  StarProposalForm s1=new StarProposalForm(driver);
  s1.setGender();
  s1.setuEmail();
  s1.setAdd1();
  s1.setAdd2();
  s1.setCity();
  s1.setProposerAreaId();
  s1.setAnnualIncome();
  s1.setPanNumber();
  s1.setDocType();
  s1.AddressProofDocumentNumber();
  s1.setIncomeSourceID();
  s1.setOccupationkyc();
  s1.setFetchKYCdETAILS();
  s1.setDocumentType();
  s1.setUpload_DocumentType();
  s1.setPhotograph();
  s1.setUpload_PhotographPhotograph();
  s1.setForm60();
  s1.setRelationship();
  s1.setTitle();
  s1.setFirstNme();
  s1.setLastname();
  s1.setNomineeName();
  s1.setNomineeAge();
  s1.setRelation();
  s1.setIsAnotherNominee_no();
  s1.setRelationshipId__1();
  s1.setGender_Female();
  s1.setHeight__1();
  s1.setWeight__1();
  s1.setOccupationId__1();
  s1.setSendbutton();

  //
 }
}
