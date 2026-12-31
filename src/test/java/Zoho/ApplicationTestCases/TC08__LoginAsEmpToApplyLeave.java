package Zoho.ApplicationTestCases;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utility.BaseTest;
import Utility.ListenerLogic;
import Utility.RetryLogic;
import ZohoApplication.Pages.HomePage;
import ZohoApplication.Pages.LoginPage;

@Listeners(ListenerLogic.class)
public class TC08__LoginAsEmpToApplyLeave extends BaseTest {
	 @Test(retryAnalyzer = RetryLogic.class)
	 public void ApplyLeaveAsEmp() {
		 Reporter.log("Launch Zoho people web page successfully");
		 LoginPage loginpage=new LoginPage(driver);
		 HomePage homepage=new HomePage(driver);
		 
		 
		 loginpage.ClickSignin();
		 Reporter.log("Click Signin successfully");
		 loginpage.EnterUserName("abhishek331d@gmail.com");
		 Reporter.log("Enter user Name successfully");
		 loginpage.ClickNxtbtn();
		 Reporter.log("Click next button successfully");
		 loginpage.EnterPassword();
		 Reporter.log("Enter password successfully");
		 loginpage.ClickNxtbtn();
		 Reporter.log("Click next button successfully");
		 Assert.assertEquals(driver.getTitle(), "Zoho Accounts");
		 Reporter.log("Verify login as Employee successfully using assertion");
		 
		 homepage.ClickLeave();
		 homepage.hoverOnCasualLeave();
		 homepage.AppylLeave();
		 homepage.selectDateFrom();
		 homepage.NextMonth1();
		 homepage.selectDate1();
		 
		 homepage.selectDateTo();
		 
//		 homepage.selectDate2();
		 homepage.EnterEmail();
		 homepage.LeaveReason();
		 homepage.ClickSubmit();
		 Assert.assertEquals(homepage.VerifyLeaveApply(), "Record added successfully.");
		
	 }

}
