package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import constants.constantPath;
import utility.PropOperations;

//users can create object of class and can call the method so making class as abtract.
public abstract class ControlActions {

	// we declared launchBrowser() method static so declaring driver as static.
	// driver should be accessible in pages and base packages only so declaring it
	// as protected also.
	protected static WebDriver driver;
	public static PropOperations propOperations;

	// With class we directly calling launchBrowser() method so making it static.
	static public void launchBrowser() {
		propOperations = new PropOperations(constantPath.DEV_ENV_FILEPATH);
		System.setProperty(constantPath.CHROME_DRIVER_KEY, constantPath.CHROME_DRIVER_EXE_PATH);
		driver = new ChromeDriver();
		driver.get(propOperations.getValue("url"));
		driver.manage().window().maximize();
	}

	protected void setText() {

	}

	public static void closeBrowser() {
		driver.close();
	}

	protected WebElement getElement(String locatorType, String locatorValue, boolean isWaitRequired) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement e= null;
		switch(locatorType.toUpperCase()) {
		
		case "XPATH":
			if(isWaitRequired) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locatorValue)));
			}else {
				driver.findElement(By.xpath(locatorValue));
			}
			break;
			
		case "CSS":
			if(isWaitRequired) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(locatorValue)));
			}else {
				driver.findElement(By.cssSelector(locatorValue));
			}
			break;
			
		case "ID":
			if(isWaitRequired) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(locatorValue)));
			}else {
				driver.findElement(By.id(locatorValue));
			}break;
			
		case "NAME":
			if(isWaitRequired) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(locatorValue)));
			}else {
				driver.findElement(By.name(locatorValue));
			}break;
			
		case "LINKTEXT":
			if(isWaitRequired) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(locatorValue)));
			}else {
				driver.findElement(By.linkText(locatorValue));
			}break;
			
		case "PARTIALLINKTEXT":
			if(isWaitRequired) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText(locatorValue)));
			}else {
				driver.findElement(By.partialLinkText(locatorValue));
			}break;
			
		case "CLASSNAME":
			if(isWaitRequired) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.className(locatorValue)));
			}else {
				driver.findElement(By.className(locatorValue));
			}break;
			
		case "TAGNAME":
			if(isWaitRequired) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName(locatorValue)));
			}else {
				driver.findElement(By.tagName(locatorValue));
			}break;
			
		default:
			System.out.println("Locator is Invalid");
		}break;
		return e;
	}
}
