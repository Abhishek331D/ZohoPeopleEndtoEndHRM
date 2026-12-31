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
public class TC09__LoginAsAdminToApprovalsOrRejectLeave extends BaseTest {
	 @Test(retryAnalyzer = RetryLogic.class)
	 public void AcceptOrRejectTheEmpLeave() {
		 Reporter.log("Launch Zoho people web page successfully");
		 LoginPage loginpage=new LoginPage(driver);
		 HomePage homepage=new HomePage(driver);
		 
		 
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
		 Assert.assertEquals(driver.getTitle(), "Zoho Accounts");
		 Reporter.log("Verify login as Employee successfully using assertion");
		 
		 homepage.ClickApprovals();
		 homepage.HoverOnLeaveRequest();
		 homepage.AcceptApprove();
		 homepage.ClickApprove();
		 Assert.assertEquals(homepage.VerifyLeaveApprove(), "Approved successfully");
		
	 }

}
