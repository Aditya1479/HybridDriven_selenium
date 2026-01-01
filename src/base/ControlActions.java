package base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import constants.constantPath;
import utility.PropOperations;

//users can create object of class and can call the method so making class as abstract.
public abstract class ControlActions {

	// we declared launchBrowser() method static so declaring driver as static.
	// driver should be accessible in pages and base packages only so declaring it
	// as protected also.
	protected static WebDriver driver;
	public static PropOperations propOperations;
	private static WebDriverWait wait;

	// With class we directly calling launchBrowser() method so making it static.
	static public void launchBrowser() {
		propOperations = new PropOperations(constantPath.DEV_ENV_FILEPATH);
		System.setProperty(constantPath.CHROME_DRIVER_KEY, constantPath.CHROME_DRIVER_EXE_PATH);
		driver = new ChromeDriver();
		driver.get(propOperations.getValue("url"));
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(constantPath.WAIT));
	}

	protected void setText() {

	}

	public static void closeBrowser() {
		driver.close();
	}

	protected WebElement getElement(String locatorType, String locatorValue, boolean isWaitRequired) {

		WebElement e = null;
		switch (locatorType.toUpperCase()) {

		case "XPATH":
			if (isWaitRequired) {
				e = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locatorValue)));
			} else {
				e = driver.findElement(By.xpath(locatorValue));
			}
			break;

		case "CSS":
			if (isWaitRequired) {
				e = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(locatorValue)));
			} else {
				e = driver.findElement(By.cssSelector(locatorValue));
			}
			break;

		case "ID":
			if (isWaitRequired) {
				e = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(locatorValue)));
			} else {
				e = driver.findElement(By.id(locatorValue));
			}
			break;

		case "NAME":
			if (isWaitRequired) {
				e = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(locatorValue)));
			} else {
				e = driver.findElement(By.name(locatorValue));
			}
			break;

		case "LINKTEXT":
			if (isWaitRequired) {
				e = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(locatorValue)));
			} else {
				e = driver.findElement(By.linkText(locatorValue));
			}
			break;

		case "PARTIALLINKTEXT":
			if (isWaitRequired) {
				e = wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText(locatorValue)));
			} else {
				e = driver.findElement(By.partialLinkText(locatorValue));
			}
			break;

		case "CLASSNAME":
			if (isWaitRequired) {
				e = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className(locatorValue)));
			} else {
				e = driver.findElement(By.className(locatorValue));
			}
			break;

		case "TAGNAME":
			if (isWaitRequired) {
				e = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName(locatorValue)));
			} else {
				e = driver.findElement(By.tagName(locatorValue));
			}
			break;

		default:
			System.out.println("Locator is Invalid");
			break;
		}
		return e;
	}
	
	
	protected void clickOnElement(String locatorType, String locatorValue, boolean isWaitRequired) {
		/*
		 * WebElement e = getElement(locatorType, locatorValue, isWaitRequired);
		 * wait.until(ExpectedConditions.elementToBeClickable(e)).click();
		 */
		clickOnElement(locatorType, locatorValue, isWaitRequired,true);
	}
	
	protected void clickOnElement(WebElement element, boolean isWaitRequired) {		
		 if (isWaitRequired) {
			 try {
				Thread.sleep(1000);
			 } catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 }
		        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		    } else {
		       element.click();
		    }	 
		
	}
	protected void clickOnElement(String locatorType,String locatorValue,boolean isWaitRequired,boolean iswaitrequiredBeforeClick) {
		WebElement e = getElement(locatorType, locatorValue, isWaitRequired);
		if(iswaitrequiredBeforeClick) {
			waitForElementToBeClickable(e);
		}
			e.click();
	}

	protected void waitForElementToBeVisible(WebElement e) {

		wait.until(ExpectedConditions.visibilityOf(e));
	}

	protected void waitForElementToBeClickable(WebElement e) {

		wait.until(ExpectedConditions.elementToBeClickable(e));
	}

	protected void waitForElementToBeInvisible(WebElement e) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(constantPath.FAST_WAIT));
		wait.until(ExpectedConditions.invisibilityOf(e));
	}

	protected boolean isElementDisplayed(WebElement e) {
		try {
			return e.isDisplayed();
		} catch (Exception ne) {
			return false;
		}
	}

	protected boolean isElementDisplayedWithWait(WebElement e) {
		try {
			wait.until(ExpectedConditions.visibilityOf(e));
			return true;
		} catch (Exception ne) {
			return false;
		}
	}

	protected boolean isElementDisplayedWithWait(WebElement e, int timeout) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
			wait.until(ExpectedConditions.visibilityOf(e));
			return true;
		} catch (Exception ne) {
			return false;
		}
	}

	protected String getCurrentUrl() {
		return driver.getCurrentUrl();
	}

	public static void takeScreenShot(String fileName) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File srcFile = ts.getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(srcFile, new File(".//screenshots/" + fileName + ".png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	protected List<String> getElementTextList(List<WebElement> listOfWebElements) {
		List<String> listOfElementText = new ArrayList<String>();
		for (WebElement element : listOfWebElements) {
			listOfElementText.add(element.getText());
		}
		return listOfElementText;
	}
	
	protected String getTextOfAnElement(String locatorType, String locatorValue, boolean isWaitRequired) {
		 return getElement(locatorType, locatorValue, isWaitRequired).getText();
	}
	protected String getTextOfAnElement(WebElement e, boolean isWaitRequired) {
		if(isWaitRequired) {
			waitForElementToBeVisible(e);
		}
		return e.getText();
	}
}
