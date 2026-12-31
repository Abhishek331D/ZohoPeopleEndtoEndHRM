package ZohoApplication.Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EmployeePage{
	WebDriver driver;
	WebDriverWait wait;
	//1
	@FindBy(id="zp_quickactions")
	private WebElement clickPluseIcon;
	
	@FindBy(id = "employee")
	private WebElement employee;
	
	@FindBy(id = "addRecordButton")
	private WebElement addEmployee;
	
	@FindBy(xpath = "//i[@class='PI_invtusr']")
	private WebElement Invitation;
	
	@FindBy(id="userId")
	private WebElement UserId;
	
	@FindBy(id="userFirstname")
	private WebElement FirstName;
	
	@FindBy(id="userLastname")
	private WebElement LastName;
	
	@FindBy(id="userEmail")
	private WebElement Email;
	
	@FindBy(id="account_creation-footer-submit")
	private WebElement Create;
	
	//2
	@FindBy(xpath = "(//div[contains(@id,'zp_field_') and @class='zselectbox select-js'])[1]")
	private WebElement deptTextBox;
	
	@FindBy(xpath  = "//li[@aria-label='IT']/div/span[text()='IT']")
	private WebElement deptId;
	
	@FindBy(xpath  = "//div[@id='zp_field_414614000000036275-container']/div/i/child::*")
	private WebElement JoinDateCal;
	
	@FindBy(id = "zp_field_414614000000036275-container-picker-right-month-0")
	private WebElement moveToNextMonth;
	
	@FindBy(xpath = "//div[@class='zdatetimepicker__calendar']/table/tbody/tr/td")
	private List<WebElement> SelectDate;
	
	@FindBy(id  = "add_user_data-footer-submit")
	private WebElement ClickUpdate;
	
	@FindBy(id  = "Post_Add_Actions-footer-finish")
	private WebElement ClickSubmit;
	
	//3
	
	@FindBy(xpath = "//li[@id='zpeople_search_icon']")
	private WebElement ClickSearchIcon;
	
	@FindBy(xpath = "//input[@id='zpeople_search_box']")
	private WebElement searchEmp;
	
	@FindBy(xpath = "//b[@id='ename']")
	private WebElement VerifyEmp;
	
	@FindBy(xpath = "//tbody[@id='recordContainer']/child::*")
	private List<WebElement> countEmp;
	
	//4
	@FindBy(xpath = "(//a[@data-menu-id='MyProfileMore'])[2]")
	private WebElement ClickThreeDots;
	
	@FindBy(xpath = "(//li[@data-label='View Profile'])[1]")
	private WebElement profileView;
	
	@FindBy(id = "zp_form_editin_singlerec")
	private WebElement ClickEdit;
	
	@FindBy(xpath = "//p[text()='Record updated successfully.']")
	private WebElement verifyEdit;
	
	@FindBy(xpath = "//input[@name='Nick_Name']")
	private WebElement enterNickName;
	
	@FindBy(id = "zp_forms_add_btn")
	private WebElement submit;
	
	//5
	@FindBy(xpath = "//tbody[@id='recordContainer']//label[contains(@class,'zcheckbox__label')]")
	private List<WebElement> selectEmpCheckbox;
	
	@FindBy(id = "recordDelete")
	private WebElement clickDelete;
	
	@FindBy(xpath = "//label[@for='dblCnfBtn']")
	private WebElement tickCheckBox;

	@FindBy(xpath = "//button[normalize-space()='Confirm']")
	private WebElement confirmBtn;
	
	@FindBy(xpath = "//span[contains(@class,'zalertbanner__text')]/p")
	private WebElement deleteSuccessMsg;
	
	
	
	//1
	public void ClickOnPluseIcon() {
		wait.until(ExpectedConditions.elementToBeClickable(clickPluseIcon));
		clickPluseIcon.click();
	}
	public void ClickOnEmployee() {
		wait.until(ExpectedConditions.elementToBeClickable(employee));
		employee.click();
	}
	public void ClickOnAddEmployee() {
		wait.until(ExpectedConditions.elementToBeClickable(addEmployee));
		addEmployee.click();
	}
	public void CickOnInvitation() {
		wait.until(ExpectedConditions.elementToBeClickable(Invitation));
		Invitation.click();
	}
	public void EnterUserId(String id) {
		wait.until(ExpectedConditions.visibilityOf(UserId));
		UserId.sendKeys(id);;
		
	}
	public void EnterUserFName(String FN) {
		wait.until(ExpectedConditions.visibilityOf(FirstName));
		FirstName.sendKeys(FN);
		
	}
	public void EnterUserLName(String LN) {
		wait.until(ExpectedConditions.visibilityOf(LastName));
		LastName.sendKeys(LN);
		
	}
	public void EnterEmail(String email) {
		wait.until(ExpectedConditions.visibilityOf(Email));
		Email.sendKeys(email);
		
	}
	public void ClickOnCreate() {
		wait.until(ExpectedConditions.elementToBeClickable(Create));
		Create.click();
	}
	//2
	public void ClickOnDeptTextBox() {
		wait.until(ExpectedConditions.elementToBeClickable(deptTextBox));
		deptTextBox.click();
	}
	public void ClickDeptIdIT() {
		wait.until(ExpectedConditions.elementToBeClickable(deptId));
		deptId.click();
	}
	public void ClickCallender() {

	    wait.until(ExpectedConditions.elementToBeClickable(JoinDateCal));
	    JoinDateCal.click();
	}
	
	public void ClickMoveMonth() {
		wait.until(ExpectedConditions.elementToBeClickable(moveToNextMonth));
	    moveToNextMonth.click();
	}
	public void selectJoiningDate() {
		

	    SelectDate.get(20).click();
	}
	public void ClickUpdate() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickUpdate));
		ClickUpdate.click();
	}
	
	public void ClickSubmit() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickSubmit));
		ClickSubmit.click();
	}
	
	//3
	public void ClickSearchbox() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickSearchIcon));
		ClickSearchIcon.click();
		
	}
	public void EnterEmpIDInSearch() {
		wait.until(ExpectedConditions.visibilityOf(searchEmp));
		searchEmp.sendKeys("ABC"+Keys.ENTER);
	}
	
	
	
	public String VrifyEname() {
		wait.until(ExpectedConditions.visibilityOf(VerifyEmp));
		String text=VerifyEmp.getText();
		return text;
		
	}
	public void ClickEmp() {
		wait.until(ExpectedConditions.elementToBeClickable(VerifyEmp));
		VerifyEmp.click();
	}
	
	public int countOfEmp() {
		int count=countEmp.size();
		return count;
	}
	
	//4
	
	public void ClickThreeDots() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickThreeDots));
		ClickThreeDots.click();
	}
	public void ProfileView() {
		wait.until(ExpectedConditions.elementToBeClickable(profileView));
		profileView.click();
	}
	public void ClickEdit() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickEdit));
		ClickEdit.click();
	}
	
	public void EnterNickName() {
		wait.until(ExpectedConditions.elementToBeClickable(enterNickName));
		
		enterNickName.sendKeys("Abhisek");
	}
	public void clickSubmitForUpdate() {
		wait.until(ExpectedConditions.elementToBeClickable(submit));
		submit.click();
	}
	
	public String VerifyEdit() {
		wait.until(ExpectedConditions.visibilityOf(verifyEdit));
		String text=verifyEdit.getText();
		
		return text;
	}
	
	//5
	public void SelectEmpCheckboxTodelete() {

	    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
	        By.xpath("//tbody[@id='recordContainer']//label[contains(@class,'zcheckbox__label')]"), 0));

	    selectEmpCheckbox.get(0).click();
	}
	public void clickDeleteBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(clickDelete));
		clickDelete.click();
	}
	public void TickCheckBoxTodelete() {
	    wait.until(ExpectedConditions.elementToBeClickable(tickCheckBox));
	    tickCheckBox.click();
	}

	public void ConfirmDelete() {
	    wait.until(ExpectedConditions.elementToBeClickable(confirmBtn));
	    confirmBtn.click();
	}
	
	

	public String getDeleteSuccessMessage() {
		 wait.until(ExpectedConditions.visibilityOf(deleteSuccessMsg));
		    return deleteSuccessMsg.getText();
	}
	
	
	
	public EmployeePage(WebDriver driver) {
		
		this.driver = driver;
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	
	
	
	
	
	
	
}
