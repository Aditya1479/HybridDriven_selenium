package testscripts;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import base.ControlActions;
import pages.DashboardPage;
import pages.LoginPage;

public class TestBase {

	LoginPage loginPage ;
	static int count=1;
	DashboardPage dashBoardPage;

	@BeforeMethod
	public void setup() {
		
		ControlActions.launchBrowser();
		loginPage = new LoginPage();
		dashBoardPage= new DashboardPage();
	}

	

	@AfterMethod
	public void tearDown(ITestResult result) {
		if(ITestResult.FAILURE== result.getStatus()) {
			ControlActions.takeScreenShot(result.getName()+ "_"+ count++);
		}
		ControlActions.closeBrowser();
	}
	
	void login() {
		loginPage.Login("kunjiradi12@gmail.com", "Aditya@3098");
		boolean loginFlag = loginPage.isLoginSuccesfullyDisplayed();
		Assert.assertTrue(loginFlag);
	}
}
