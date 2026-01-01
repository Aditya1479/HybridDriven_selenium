package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.ControlActions;

public class LoginPage extends ControlActions {

	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@id='userEmail']")
	WebElement userEmailElement;

	@FindBy(xpath = "//input[@id='userPassword']")
	WebElement userPasswordElement;

	@FindBy(xpath = "//input[@id='login']")
	WebElement loginBtnElement;
	
	@FindBy(xpath = "//div[@aria-label='Login Successfully']")
	WebElement loginSuccessfulElement;
	
	@FindBy(xpath="//div[@aria-label='Incorrect email or password.']")
	WebElement loginFailureElement;
	
	@FindBy(xpath="//div[text()='*Email is required']")
	WebElement emailIsRequiredElement;
	
	@FindBy(xpath="//div[text()='*Password is required']")
	WebElement passwordIsRequiredElement;
	 private DashboardPage dashBoardPage;

	public DashboardPage Login(String email, String Password) {
		// if you dont declared this driver will not get the username and password
		// values which are comming from LoginTest.java

		/*
		 * System.out.println("Enter Email Address"); //
		 * driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys(email);
		 * //getElement("XPATH", "//input[@id='userEmail']", false);
		 * userEmailElement.sendKeys(email);
		 * 
		 * 
		 */
		
		
		/*
		 * System.out.println("Enter Email Password"); //
		 * driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys(Password
		 * ); //getElement("XPATH", "//input[@id='userPassword']", false);
		 * userPasswordElement.sendKeys(Password);
		 */
		enterUserEmail(email);
		enterPassword(Password);
		return ClickOnLoginBtn();
		
	}
	
	public void enterUserEmail(String email) {
	    System.out.println("Enter Email Address");
	    userEmailElement.clear();
	    userEmailElement.sendKeys(email);
	}

	
	public void enterPassword(String Password) {
		System.out.println("Enter Email Password");
		userPasswordElement.sendKeys(Password);
		
	}
	
	
	public DashboardPage ClickOnLoginBtn() {
		System.out.println("Click on login button");
		loginBtnElement.click();
		
		return dashBoardPage;
	}

	public boolean isLoginSuccesfullyDisplayed() {

		//WebElement loginSuccessfulElement = getElement("XPATH", "//div[@aria-label='Login Successfully']", true);
		/*
		 * waitForElementToBeVisible(loginSuccessfulElement); return
		 * loginSuccessfulElement.isDisplayed();
		 */
		
		
		return isElementDisplayedWithWait(loginSuccessfulElement,3);
	}
	
	public boolean isLoginFailedDisplayed() {
		return isElementDisplayedWithWait(loginFailureElement,3);
	}
	
	public boolean isEmailRequiredDisplayed() {
		return isElementDisplayed(emailIsRequiredElement);
	}
	
	public boolean isPasswordRequiredDisplayed() {
		return isElementDisplayed(passwordIsRequiredElement);
	}
	
	public String currentUrl() {
		return getCurrentUrl();
	}
	
}
