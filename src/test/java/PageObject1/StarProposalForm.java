package PageObject1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StarProposalForm extends BasePage {
   public StarProposalForm(WebDriver driver){
       super(driver);
   }
   @FindBy(xpath = "//select[@name='proposerGender']")
    WebElement gender;

    @FindBy(xpath = "//input[@name='proposerEmail']")
    WebElement uEmail;

    @FindBy(xpath = "//input[@name='proposerAddressOne']")
    WebElement add1;

    @FindBy(xpath = "//input[@name='proposerAddressTwo']")
    WebElement add2;

    @FindBy(xpath = "//input[@name='annualIncome']")
    WebElement AnnualIncome;

    @FindBy(xpath = "//input[@name='panNumber']")
    WebElement PanNumber;

    @FindBy(xpath = "//select[@id='city']")
     WebElement city;

    @FindBy(xpath = "//select[@id='proposerAreaId']")
    WebElement proposerAreaId;

    @FindBy(xpath = "//select[@id='idOrAddressProofDocumentId']")
    WebElement DocType;

    @FindBy(xpath = "//input[@id='idOrAddressProofDocumentNumber']")
    WebElement AddressProofDocumentNumber;

    @FindBy(xpath = "//select[@id='incomeSourceId']")
    WebElement IncomeSourceID;

    @FindBy(xpath = "//select[@id='kyc_Occupation']")
    WebElement Occupationkyc;

    @FindBy(xpath = "//button[@id='fetch-kyc-details']")
    WebElement fetchKYCdETAILS;

 @FindBy(xpath = "//input[@id='idOrAddressProofDocument']")
 WebElement DocumentType;

 @FindBy(xpath = "//i[@id='idOrAddressProofDocument_uploadFlag']")
 WebElement Upload_DocumentType;

 @FindBy(xpath = "//input[@id='photographDocument']")
 WebElement Photograph;

 @FindBy(xpath = "//i[@id='photographDocument_uploadFlag']")
 WebElement Upload_Photograph;

 @FindBy(xpath = "//input[@id='form60Document']")
 WebElement Form60;

 @FindBy(xpath = "//select[@id='familyRelationshipId']")
 WebElement Relationship;

 @FindBy(xpath = "//select[@id='familyMemberTitleId']")
 WebElement title;

 @FindBy(xpath = "//input[@id='familyMemberFirstName']")
 WebElement FirstNme;

 @FindBy(xpath = "//input[@id='familyMemberLastName']")
 WebElement Lastname;

 @FindBy(xpath = "//input[@id='nomineeName']")
 WebElement NomineeName;

 @FindBy(xpath = "//select[@id='nomineeAge']")
 WebElement NomineeAge;

 @FindBy(xpath = "//select[@id='nomineeRelationship']")
 WebElement Relation;

 @FindBy(xpath = "//label[@for='isAnotherNominee_no']")
 WebElement isAnotherNominee_no;

 @FindBy(xpath = "//select[@id='relationshipId__1']")
 WebElement relationshipId__1;

 @FindBy(xpath = "//input[@id='name__1']")
 WebElement FullName;

 @FindBy(xpath = "//label[normalize-space()='Female']")
 WebElement Gender_Female;

 @FindBy(xpath = "//select[@id='dobDay__1']")
 WebElement dobDay__1;

 @FindBy(xpath = "//select[@id='dobMonth__1']")
 WebElement dobMonth__1;

 @FindBy(xpath = "//select[@id='dobYear__1']")
 WebElement dobYear__1;

 @FindBy(xpath = "//select[@name='height__1']")
 WebElement height__1;

 @FindBy(xpath = "//input[@name='weight__1']")
 WebElement weight__1;

 @FindBy(xpath = "//select[@name='occupationId__1']")
 WebElement occupationId__1;

 @FindBy(xpath = "//button[@id='sendbutton']")
 WebElement sendbutton;

 @FindBy(xpath="//span[@id='totalPremiumShow']")
 WebElement totalPremiumProposalPage;

 @FindBy(xpath = "//a[normalize-space()='x']")
 WebElement cross;

 public void setGender(){ gender.sendKeys("Female");}
 public void setuEmail(){uEmail.sendKeys("pjyotit1996@gmail.com");}
 public void setAdd1(){add1.sendKeys("delhi");}
 public void setAdd2(){add2.sendKeys("delhi");}
 public void setCity(){city.sendKeys("Delhi Cantonment");}
 public void setProposerAreaId() throws InterruptedException {Thread.sleep(1000);proposerAreaId.sendKeys("Delhi - 10");}
 public void setAnnualIncome(){ AnnualIncome.sendKeys("10000000");}
 public void setPanNumber(){ PanNumber.sendKeys("CBUPT1558B");}
 public void setDocType(){DocType.sendKeys("Voter ID");}
 public void AddressProofDocumentNumber(){ AddressProofDocumentNumber.sendKeys("23433433433");}
 public void setIncomeSourceID(){IncomeSourceID.sendKeys("Salary");}
 public void setOccupationkyc(){Occupationkyc.sendKeys("SelfEmployed");}
 public void setFetchKYCdETAILS() throws InterruptedException {fetchKYCdETAILS.click();
 Thread.sleep(1000);}
 public void setDocumentType(){DocumentType.sendKeys("/home/policyx/Downloads/Unlisted_Shares_Price_List.pdf");}
 public void setUpload_DocumentType() throws InterruptedException {
  Upload_DocumentType.click();
  try {
   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
   wait.until(ExpectedConditions.alertIsPresent());
   Alert alert = driver.switchTo().alert();
   System.out.println("Alert text: " + alert.getText());
   alert.accept();
  } catch (Exception e) {
   System.out.println("No alert present.");
  }
  }
 public void setPhotograph(){Photograph.sendKeys("/home/policyx/Downloads/Unlisted_Shares_Price_List.pdf");}
 public void setUpload_PhotographPhotograph() throws InterruptedException {Upload_Photograph.click();
  try {
   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
   wait.until(ExpectedConditions.alertIsPresent());
   Alert alert = driver.switchTo().alert();
   System.out.println("Alert text: " + alert.getText());
   alert.accept();
  } catch (Exception e) {
   System.out.println("No alert present.");
  }}
 public void setForm60(){Form60.sendKeys("/home/policyx/Downloads/Unlisted_Shares_Price_List.pdf");}
 public void setRelationship(){Relationship.sendKeys("Spouse");}
 public void setTitle(){title.sendKeys("Mr.");}
 public void setFirstNme(){FirstNme.sendKeys("Jyoti");}
 public void setLastname(){Lastname.sendKeys("Tiwari");}
 public void setNomineeName(){NomineeName.sendKeys("Ankit");}
 public void setNomineeAge(){NomineeAge.sendKeys("30");}
 public void setRelation(){Relation.sendKeys("Spouse");}
 public void setIsAnotherNominee_no(){isAnotherNominee_no.click();}
 public void setRelationshipId__1(){relationshipId__1.sendKeys("Self");}
 //public void setFullName(){}
 public void setGender_Female(){Gender_Female.click();}
 //public void setDobDay__1(){dobDay__1.sendKeys("01");}
// public void  setDobMonth__1(){}
// public void setDobYear__1(){}
 public void setHeight__1(){height__1.sendKeys("5 Feet and 4 inches or 163cm");}
 public void setWeight__1(){weight__1.sendKeys("55");}
 public void setOccupationId__1(){occupationId__1.sendKeys(" BUSINESS/TRADERS");}
 public void setSendbutton(){sendbutton.click();}
    public String setTotalPremiumProposalPage() {

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOf(totalPremiumProposalPage));
        String s=totalPremiumProposalPage.getText().trim();
        s = s.replaceAll("[^0-9]", "");
      //  System.out.println(s);
        return s;
    }

public void setCross(){
     WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
     wait.until(ExpectedConditions.visibilityOf(cross));
     cross.click();
 }
 //span[normalize-space()='Total Premium :']

 public void navigate(){
    driver.navigate().back();
 }

}
