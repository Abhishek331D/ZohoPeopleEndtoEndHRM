package ZohoApplication.Pages;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	
	//a[text()='Leave']
	WebDriver driver;
	WebDriverWait wait;
	
	//6
	@FindBy(xpath = "//a[text()='Leave']")
	private WebElement ClickLeave;
	
	@FindBy(xpath = "//div[contains(@aria-label,'Casual Leave')]")
	private WebElement casualLeaveCard;
	
	@FindBy(xpath = "(//button[@id='zp_apllv'])[1]")
	private WebElement ApplyLeave;
	
	@FindBy(xpath = "//div[@class='zdatetimefield__iconlabel']/i/child::*")
	private List<WebElement> selectDateBW;
	
	@FindBy(xpath = "//button[@title='Next Month']/i/child::*")
	private List<WebElement> NextMonth;
	
	@FindBy(xpath = "//div[@class='zdatetimepicker__calendar']/table/tbody/tr/td")
	private List<WebElement> selectDate;
	
	@FindBy(xpath = "//input[@name='TeamEmailID']")
	private WebElement email;
	
	@FindBy(xpath = "//textarea[@name='Reasonforleave']")
	private WebElement reason;
	
	@FindBy(xpath = "//button[@id='zp_forms_add_btn']")
	private WebElement submit;
	
	@FindBy(xpath = "//span[contains(@class,'zalertbanner__text')]/p[normalize-space()='Record added successfully.']")
	private WebElement LeaveApplySuccessfull;
	
	//7
	@FindBy(xpath = "//a[.='Approvals']")
	private WebElement Approvals;
	
	@FindBy(xpath = "(//div[@name='approval_card'])[2]")
	private WebElement HoveroverOnLeaveRequest;
	
	@FindBy(xpath = "(//div[@id='zp_approval_actiondiv']/div/button[.='Approve'])[2]")
	private WebElement AcceptApprove;
	
	@FindBy(xpath = "//button[@id='yesBtn']")
	private WebElement ClickApprove;
	
	@FindBy(xpath = "//span[contains(@class,'zalertbanner__text')]/p[normalize-space()='Approved successfully']")
	private WebElement verifyLeaveApprove;
	
	
	
	public void ClickLeave() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickLeave));
		ClickLeave.click();
	}
	public void hoverOnCasualLeave() {
	    wait.until(ExpectedConditions.visibilityOf(casualLeaveCard));
	    Actions ac = new Actions(driver);
	    ac.moveToElement(casualLeaveCard).pause(Duration.ofMillis(500)).perform();
	}
	public void AppylLeave() {
		wait.until(ExpectedConditions.elementToBeClickable(ApplyLeave));
		ApplyLeave.click();
	}
	//from
	public void selectDateFrom() {
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//div[@class='zdatetimefield__iconlabel']/i/child::*"), 0));
		selectDateBW.get(0).click();
	}
	public void NextMonth1() {
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//button[@title='Next Month']/i/child::*"), 0));
		NextMonth.get(0).click();
	}
	public void selectDate1() {
		selectDate.get(28).click();//jan 15 2027 16 17 18 19 20 21 22 23
	}
	//to
	public void selectDateTo() {
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//button[@title='Next Month']/i/child::*"), 1));
		selectDateBW.get(1).click();
	}
//	public void selectDate2() {
//		selectDate.get(58).click();//jan 18 2027 58 57 56
//	}
	
	public void EnterEmail() {
		wait.until(ExpectedConditions.visibilityOf(email));
		email.sendKeys("abhishek331d@gmail.com");
	}
	public void LeaveReason() {
		wait.until(ExpectedConditions.visibilityOf(reason));
		reason.sendKeys("festival");
	}
	public void ClickSubmit() {
		wait.until(ExpectedConditions.elementToBeClickable(submit));
		submit.click();
		
	}
	public String VerifyLeaveApply() {
		wait.until(ExpectedConditions.visibilityOf(LeaveApplySuccessfull));
		String text=LeaveApplySuccessfull.getText();
		return text;
	}
	
	//7
	public void ClickApprovals() {
		wait.until(ExpectedConditions.elementToBeClickable(Approvals));
		Approvals.click();
	}
	public void HoverOnLeaveRequest() {
		wait.until(ExpectedConditions.elementToBeClickable(HoveroverOnLeaveRequest));
		Actions as=new Actions(driver);
		as.moveToElement(HoveroverOnLeaveRequest).perform();
	}
	public void AcceptApprove() {
		wait.until(ExpectedConditions.elementToBeClickable(AcceptApprove));
		AcceptApprove.click();
	}
	
	public void ClickApprove() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickApprove));
		ClickApprove.click();
	}
	public String VerifyLeaveApprove() {
		wait.until(ExpectedConditions.elementToBeClickable(verifyLeaveApprove));
		String text=verifyLeaveApprove.getText();
		return text;
	}
	
	
	
	
	public HomePage(WebDriver driver) {
		this.driver = driver;                                        // assign the field
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // create the wait here
		PageFactory.initElements(driver, this);
	}

}
