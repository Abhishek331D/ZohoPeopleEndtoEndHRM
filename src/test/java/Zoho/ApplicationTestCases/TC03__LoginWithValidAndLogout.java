package Zoho.ApplicationTestCases;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utility.BaseTest;
import Utility.ListenerLogic;
import Utility.RetryLogic;
import ZohoApplication.Pages.LoginPage;

@Listeners(ListenerLogic.class)
public class TC03__LoginWithValidAndLogout extends BaseTest{
	 @Test(retryAnalyzer = RetryLogic.class)
	 public void LoginProces() {
		 Reporter.log("Launch Zoho people web page successfully");
		 LoginPage loginpage=new LoginPage(driver);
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
		 Reporter.log("Verify login successfully using assertion");
		 
		 loginpage.ClickProfile();
		 Reporter.log("Click profile icon successfully");
		 loginpage.Logout();
		 Reporter.log("Click logout button successfully");
		 Assert.assertEquals(driver.getTitle(), "Logout Successful - Zoho People");
		 Reporter.log("Verify logout successfully using assertion");
	 }

}
