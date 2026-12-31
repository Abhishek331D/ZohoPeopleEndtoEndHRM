package ZohoApplication.Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class LoginPage {
	WebDriver driver;
	WebDriverWait wait;
	//step 1
	@FindBy(xpath = "//a[@class='zgh-login']")
	private WebElement Signin;
	
	@FindBy(xpath = "//input[@id='login_id']")
	private WebElement UserName;
	
	@FindBy(xpath = "//button[@id='nextbtn']")
	private WebElement NxtBtn;
	
	@FindBy(xpath = "//input[@id='password']")
	private WebElement Password;
	
	@FindBy(xpath = "//div[@class='fielderror errorlabel']")
	private WebElement inValidUsername;
	
	@FindBy(id = "zpeople_userimage")
	private WebElement Profile;
	
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement siginOut;
	
	public void ClickSignin() {
		wait.until(ExpectedConditions.elementToBeClickable(Signin));
		Signin.click();
		
	}
	public void EnterUserName(String email) {
		wait.until(ExpectedConditions.visibilityOf(UserName));
		UserName.sendKeys(email);
		
	}
	
	public String VerifyUN() {
		wait.until(ExpectedConditions.visibilityOf(inValidUsername));
		String text=inValidUsername.getText();
		return text;
	}
	public void ClickNxtbtn() {
		wait.until(ExpectedConditions.elementToBeClickable(NxtBtn));
		NxtBtn.click();
	}
	
	public void EnterPassword() {
		wait.until(ExpectedConditions.visibilityOf(Password));
		Password.sendKeys("Asdfghjkl@234qwer");
	}
	
	//change home page next
	public void ClickProfile() {
		wait.until(ExpectedConditions.visibilityOf(Profile));
		Profile.click();
	}
	public void Logout() {
		wait.until(ExpectedConditions.elementToBeClickable(siginOut));
		siginOut.click();
		
	}
	
	//step 3
			public LoginPage(WebDriver driver) {
				this.driver = driver;                                        // assign the field
		        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // create the wait here
				PageFactory.initElements(driver, this);
			}

}
