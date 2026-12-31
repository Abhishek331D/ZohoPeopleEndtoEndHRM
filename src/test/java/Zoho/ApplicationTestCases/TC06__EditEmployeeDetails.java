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
public class TC06__EditEmployeeDetails extends BaseTest{
	 @Test(retryAnalyzer = RetryLogic.class)
	public void EditEmpDetails() {
		 Reporter.log("Launch Zoho people web page successfully");
		 LoginPage loginpage=new LoginPage(driver);
		 EmployeePage empPage=new EmployeePage(driver);
		 SoftAssert s1=new SoftAssert();
		 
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
		 Reporter.log("Search Emp Id ABC successfully");
		 s1.assertEquals(empPage.VrifyEname(), "Diwakar Abhishek");
		 Reporter.log("Search emp id is get id is verified successfully");
		 empPage.ClickEmp();
		 Reporter.log("Click Emp name Diwakar Abhishek successfully");
		 
		 
		 empPage.ClickThreeDots();
		 Reporter.log("Click Three dots successfully");
		 empPage.ProfileView();
		 Reporter.log("Click profile view successfully");
		 empPage.ClickEdit();
		 Reporter.log("Click Edit successfully");
		 empPage.EnterNickName();
		 empPage.clickSubmitForUpdate();
		 s1.assertEquals(empPage.VerifyEdit(), "Record updated successfully.");
		
	 }

}
