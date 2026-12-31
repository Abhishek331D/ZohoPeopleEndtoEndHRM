package Zoho.ApplicationTestCases;


import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utility.BaseTest;
import Utility.ListenerLogic;
import Utility.RetryLogic;
import ZohoApplication.Pages.EmployeePage;
import ZohoApplication.Pages.LoginPage;

@Listeners(ListenerLogic.class)
public class TC07__DeleteEmployeeRecord extends BaseTest{
	 @Test(retryAnalyzer = RetryLogic.class)
	 public void DeleteEmpRecord() {
		 Reporter.log("Launch Zoho people web page successfully");
		 LoginPage loginpage=new LoginPage(driver);
		 EmployeePage emppage=new EmployeePage(driver);
		 
		 SoftAssert s1= new SoftAssert();
		 loginpage.ClickSignin();
		 Reporter.log("Click Signin successfully");
		 loginpage.EnterUserName("abhishek2334d@gmail.com");
		 Reporter.log("Enter user Name successfully");
		 loginpage.ClickNxtbtn();
		 Reporter.log("Click next button successfully");
		 loginpage.EnterPassword();
		 Reporter.log("Enter password successfully");
		 loginpage.ClickNxtbtn();
		 Reporter.log("Click next button successfully");
		 s1.assertEquals(driver.getTitle(), driver.getTitle());
		 Reporter.log("Verify login successfully using assertion");
		 
		 emppage.ClickOnPluseIcon();
		 Reporter.log("Click On Pluse Icon successfully");
		 emppage.ClickOnEmployee();
		 Reporter.log("Click On Employee successfully");
		 
		 emppage.SelectEmpCheckboxTodelete();
		 Reporter.log("Click checkbox to select employee to delete successfully");
		 emppage.clickDeleteBtn();
		 Reporter.log("Click Delete button successfully");
		 emppage.TickCheckBoxTodelete();
		 Reporter.log("Click checkbot to confirm delete successfully");
		 emppage.ConfirmDelete();
		 Reporter.log("Click Confirm employee permanently detele  successfully");
		 String actualMsg = emppage.getDeleteSuccessMessage();
		 Assert.assertEquals(actualMsg, "Record deleted successfully");
		 Reporter.log("Verified detele successfully by getting popup message");
		 
		
		
	 }

}
