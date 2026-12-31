package Zoho.ApplicationTestCases;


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
public class TC04__LoginAndAddEmployee extends BaseTest{
	 @Test(retryAnalyzer = RetryLogic.class)
	 public void AddEmployee() {
		 Reporter.log("Launch Zoho people web page successfully");
		 LoginPage loginpage=new LoginPage(driver);
		 EmployeePage emppage=new EmployeePage(driver);
		 
		 SoftAssert s1= new SoftAssert();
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
		 s1.assertEquals(driver.getTitle(), driver.getTitle());
		 Reporter.log("Verify login successfully using assertion");
		 
		 emppage.ClickOnPluseIcon();
		 Reporter.log("Click On Pluse Icon successfully");
		 emppage.ClickOnEmployee();
		 Reporter.log("Click On Employee successfully");
		 
		 int beforeAddEmpCount= emppage.countOfEmp();
		 emppage.ClickOnAddEmployee();
		 Reporter.log("Click On addEmployee successfully");
		 emppage.CickOnInvitation();
		 Reporter.log("Click Invitation successfully");
		 emppage.EnterUserId("B1");
		 Reporter.log("Enter user id successfully");
		 emppage.EnterUserFName("Abhishek");
		 Reporter.log("Enter First name successfully");
		 emppage.EnterUserLName("D");
		 Reporter.log("Enter Last Name successfully");
		 emppage.EnterEmail("abhishek3334d@gmail.com");
		 Reporter.log("Enter Email successfully");
		 emppage.ClickOnCreate();
		 Reporter.log("Click on create button successfully");
		 
		 emppage.ClickOnDeptTextBox();
		 Reporter.log("Click on Dept text box successfully");
		 emppage.ClickDeptIdIT();
		 Reporter.log("Click on IT dept successfully");
		 emppage.ClickCallender();
		 emppage.ClickMoveMonth();
		 emppage.selectJoiningDate();
		 Reporter.log("Select joining date  successfully");
		 emppage.ClickUpdate();
		 Reporter.log("Click on Update button successfully");
		 emppage.ClickSubmit();
		 Reporter.log("Click on Submit button successfully");
		 int AfterAddEmpCount=emppage.countOfEmp();
		 s1.assertEquals(beforeAddEmpCount<AfterAddEmpCount, true);
		 Reporter.log("Verified on Employee added successfully");
	 }

}
