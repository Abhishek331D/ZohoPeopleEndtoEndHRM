package Zoho.ApplicationTestCases;


import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utility.BaseTest;
import Utility.ListenerLogic;
import Utility.RetryLogic;
import ZohoApplication.Pages.EmployeePage;
import ZohoApplication.Pages.LoginPage;

@Listeners(ListenerLogic.class)
public class TC05__SearchEmployeeNameOrIDAndVeriyi extends BaseTest{
	 @Test(retryAnalyzer = RetryLogic.class)
	public void SearchEmpNameOrIdAndVerify() {
		 Reporter.log("Launch Zoho people web page successfully");
		 LoginPage loginpage=new LoginPage(driver);
		 EmployeePage empPage=new EmployeePage(driver);
		 loginpage.ClickSignin();
		 Reporter.log("Click Signin successfully");
		 loginpage.EnterUserName("abhishek334d@gmail.com");
		 Reporter.log("Enter user Name successfully");
		 loginpage.ClickNxtbtn();
		 Reporter.log("Click next button successfully");
		 loginpage.EnterPassword();
		 Reporter.log("Enter password successfully");
		 loginpage.ClickNxtbtn();
		 Reporter.log("Click next button successfully");
		 Assert.assertEquals(driver.getTitle(), "Zoho Accounts");
		 Reporter.log("Verify login successfully using assertion");
		 
		 empPage.ClickSearchbox();
		 empPage.EnterEmpIDInSearch();
		 Assert.assertEquals(empPage.VrifyEname(), "Diwakar Abhishek");
		
	 }

}
