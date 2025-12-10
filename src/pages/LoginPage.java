package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.ControlActions;

public class LoginPage extends ControlActions{

	public void Login(String email, String Password) {
		System.out.println("Enter Email Address");
		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys(email);
		
		System.out.println("Enter Email Password");
		driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys(Password);
		
		System.out.println("Click on login button");
		driver.findElement(By.xpath("//input[@id='login']")).click();
	}
	
	public boolean isLoginSuccesfullyDisplayed() {
		
		WebElement loginSuccessfulElement= getElement("XPATH", "//div[@aria-label='Login Successfully']", true);
		return loginSuccessfulElement.isDisplayed();
	}
}
