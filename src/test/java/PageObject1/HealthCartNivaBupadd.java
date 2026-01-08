package PageObject1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HealthCartNivaBupadd extends BasePage{
    public HealthCartNivaBupadd(WebDriver driver){super(driver);}
    @FindBy(xpath = "//div[@class='col-sm-6 text-center']//button[@id='add_product']")
    WebElement add_Policy;

    @FindBy(xpath = "//input[@id='name']")
    WebElement name;

    @FindBy(xpath = "//input[@id='email']")
    WebElement email;

    @FindBy(xpath = "//button[@name='sendButton_single']")
    WebElement proceed_first_step;

    @FindBy(xpath = "//select[@id='company']")
    WebElement select_company;
    // Select company_dd=new Select(select_company);
    @FindBy(xpath = "//select[@id='plan']")
    WebElement select_plan;

    @FindBy(xpath = "//div[contains(@class,'steps step-1 w-100 m-0 row')]//button[contains(@name,'sendButton_single')][normalize-space()='Proceed']")
    WebElement proceed_second_step;

    @FindBy(xpath = "//select[@id='cd_coverage']")
    WebElement select_coverage;

    @FindBy(xpath = "//select[@name='cd_day']")
    WebElement cd_day;

    @FindBy(xpath = "//select[@name='cd_month']")
    WebElement cd_month;

    @FindBy(xpath = "//select[@name='cd_year']")
    WebElement cd_year;

    @FindBy(xpath = "//div[contains(@class,'steps step-2 w-100 m-0 row')]//button[contains(@name,'sendButton_single')][normalize-space()='Proceed']")
    WebElement proceed_third_step;

    @FindBy(xpath = "//input[@id='cd_pincode']")
    WebElement cd_pincode;

    @FindBy(xpath = "//div[contains(@class,'steps step-3 w-100 m-0 row')]//button[contains(@name,'sendButton_single')][normalize-space()='Proceed']")
    WebElement proceed_forth_step;

    @FindBy(xpath = "//select[@name='cd_sa']")
    WebElement cd_sa;

    @FindBy(xpath = "//select[@id='cd_tenure']")
    WebElement cd_tenure;

    @FindBy(xpath = "//div[@id='cartPlanDetails']//button[contains(@name,'sendButton_single')][normalize-space()='Proceed']")
    WebElement proceed_fifth_step;
    @FindBy(xpath = "//button[normalize-space()='Confirm']")
    WebElement proceed_last_step;
    @FindBy(xpath = "//div[2]//div[9]//div[1]//div[1]//a[1]")
    WebElement fill_proposal;


    public void setAddProduct(){
        add_Policy.click();
    }
    public void set_name(String name1){
        name.clear();
        name.sendKeys(name1);
    }
    public void setEmail(String email1){
        email.clear();
        email.sendKeys(email1);
    }
    public void setProceed_first_step(){
        proceed_first_step.click();
    }
    public void setSelect_company(String companyName){
        Select company_dd=new Select(select_company);
        company_dd.selectByVisibleText(companyName);
    }
    public void setSelect_plan(String plan){
        Select plan_dd=new Select(select_plan);
        plan_dd.selectByVisibleText(plan);
    }
    public void setProceed_second_step(){
        proceed_second_step.click();
    }
    public void setSelect_coverage(String coverage1){
        Select coverage_dd=new Select(select_coverage);
        coverage_dd.selectByVisibleText(coverage1);
    }
    public void setCd_day(String day1){
        Select cd_day_dd=new Select(cd_day);
        cd_day_dd.selectByVisibleText(day1);
    }
    public void setCd_month(String month){
        Select cd_month_dd=new Select(cd_month);
        cd_month_dd.selectByVisibleText(month);
    }
    public void setCd_year(String year){
        Select cd_year_dd=new Select(cd_year);
        cd_year_dd.selectByVisibleText(year);
    }
    public void setProceed_third_step(){
        proceed_third_step.click();
    }
    public void setCd_pincode(String pincode){
        cd_pincode.sendKeys(pincode);
    }
    public void setProceed_fourth_step(){
        proceed_forth_step.click();
    }
    public void setCd_sa(String sa){
        Select cd_sa_dd=new Select(cd_sa);
        cd_sa_dd.selectByVisibleText(sa);
    }
    public void setCd_tenure(String tenure){
        Select cd_tenure_dd=new Select(cd_tenure);
        cd_tenure_dd.selectByVisibleText(tenure);
    }
    public void setProceed_fifth_step() throws InterruptedException {
        Thread.sleep(5000);
        proceed_fifth_step.click();
    }
    public void setProceed_last_step(){
        proceed_last_step.click();
    }
    public void getAccept(){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert1=driver.switchTo().alert();
            alert1.accept();
        } catch (Exception e) {
            System.out.print("Alert is not present");
        }
    }
    public void setFill_proposal() throws InterruptedException {
        Thread.sleep(5000);
        fill_proposal.click();
    }



}
