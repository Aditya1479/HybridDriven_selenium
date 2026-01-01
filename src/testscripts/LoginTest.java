package testscripts;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.ControlActions;
import constants.constantPath;
import utility.excelOperation;

public class LoginTest extends TestBase{
	
	@Test
	public void verifylogin() {

		loginPage.Login("kunjiradi12@gmail.com", "Aditya@3098");
		ControlActions.takeScreenShot("login1");
		boolean loginFlag = loginPage.isLoginSuccesfullyDisplayed();
		ControlActions.takeScreenShot("login2");
		Assert.assertTrue(loginFlag);

	}

	@Test
	public void verifyErrorMessages() {
		System.out.println("Step- Cick on Login Button");
		loginPage.ClickOnLoginBtn();
		System.out.println("verify user email password error messages are displayed");
		boolean emailErrorMessageFlag= loginPage.isEmailRequiredDisplayed();
		Assert.assertTrue(emailErrorMessageFlag);
		
		boolean passwordErrorMessageFlag= loginPage.isPasswordRequiredDisplayed();
		Assert.assertTrue(passwordErrorMessageFlag);
	}
	
	@Test
	public void verifyEmailErrorMessages() {
		System.out.println("Step- Cick on Login Button");
		loginPage.ClickOnLoginBtn();
		System.out.println("Enter Password");
		loginPage.Login("", "Aditya@3098");
		System.out.println("Verify email error message displayed");
		boolean emailErrorMessageFlag= loginPage.isEmailRequiredDisplayed();
		Assert.assertTrue(emailErrorMessageFlag);
		
		System.out.println("Verify Password error message is Not displayed");
		boolean passwordErrorMessageFlag= loginPage.isPasswordRequiredDisplayed();
		Assert.assertFalse(passwordErrorMessageFlag);
	}
	
	@Test
	public void verifyPasswordErrorMessages() {
		System.out.println("Step- Cick on Login Button");
		loginPage.ClickOnLoginBtn();
		System.out.println("verify user email password is displayed");
		loginPage.Login("kunjiradi12@gmail.com", "");
		System.out.println("Verify email error message is not displayed");
		boolean emailErrorMessageFlag= loginPage.isEmailRequiredDisplayed();
		Assert.assertFalse(emailErrorMessageFlag);
		
		System.out.println("Verify Password error message is displayed");
		boolean passwordErrorMessageFlag= loginPage.isPasswordRequiredDisplayed();
		Assert.assertTrue(passwordErrorMessageFlag);
	}
	
	@Test(dataProvider="LoginDatProvider")
	public void verifyLoginUsingDataDrivenTest(String username, String password, String loginStatus) {	
		System.out.println("Step-Login With given Credentials using Data Providers");
		loginPage.Login(username,password);
		String currentURL;
		boolean loginFlag;
		if(loginStatus.equalsIgnoreCase("pass")) {
			System.out.println("Verfiy Login Successfull Message Displayed");
			loginFlag = loginPage.isLoginSuccesfullyDisplayed();
			Assert.assertTrue(loginFlag,"Login Successfully Message was not displayed");
			
			loginFlag = loginPage.isLoginFailedDisplayed();
			Assert.assertFalse(loginFlag,"Loign Failed Message was displayed");
			
			currentURL=loginPage.currentUrl();
			System.out.println("Verify application redirected to dashboard page");
			Assert.assertTrue(currentURL.endsWith("/dashboard/dash"));
			
		}else {
			System.out.println("Verfiy Login Failed  Message Displayed");
			loginFlag = loginPage.isLoginFailedDisplayed();
			Assert.assertTrue(loginFlag,"Login Failed Message was not displayed");
			
			loginFlag = loginPage.isLoginSuccesfullyDisplayed();
			Assert.assertFalse(loginFlag,"Login Successfully Message was not displayed");
			
			currentURL=loginPage.currentUrl();
			System.out.println("Verify application redirected to same client Page");
			Assert.assertTrue(currentURL.endsWith("/auth/login"));
			
		}	

	}
	
	@DataProvider(name="LoginDatProvider")
	public Object[][] getLoginData() throws FileNotFoundException, IOException{
		return excelOperation.getRowData(constantPath.LOGIN_DATAFILE, "Login");
	}
	
}
