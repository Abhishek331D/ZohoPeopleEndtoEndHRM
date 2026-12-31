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
public class TC02__LoginWithInValidCred extends BaseTest{
	 @Test(retryAnalyzer = RetryLogic.class)
	 public void LoginProces() {
		 Reporter.log("Launch Zoho people web page successfully");
		 LoginPage loginpage=new LoginPage(driver);
		 boolean isValidUser = false;   // set true when using a valid email
		 loginpage.ClickSignin();
		 Reporter.log("Click Signin successfully");
		 loginpage.EnterUserName("abhishek234dgmail.");
		 Reporter.log("Enter Invalid user Name successfully");
		 loginpage.ClickNxtbtn();
		 Reporter.log("Click next button successfully");
//		 Assert.assertEquals(loginpage.VerifyUN(), "Invalid email address or mobile number. Check if you are entering it correctly.");
//		 Reporter.log("Verify Error message successfully");
		 if (!isValidUser) {
	            Assert.assertEquals(loginpage.VerifyUN(),
	                "Invalid email address or mobile number. Check if you are entering it correctly.");
	            Reporter.log("Verify error message successfully");
	            return;   // stops here, password steps are skipped
	        }
		 
		
		 loginpage.EnterPassword();
		 Reporter.log("Enter password successfully");
		 loginpage.ClickNxtbtn();
		 Reporter.log("Click next button successfully");
		 Assert.assertEquals(driver.getTitle(), "Zoho Accounts");
		 Reporter.log("Verify login successfully using assertion");
	 }

}
