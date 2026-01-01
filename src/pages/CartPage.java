package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.ControlActions;

public class CartPage extends ControlActions {
	
	@FindBy(xpath="//div[@class='cart']/ul")
	List<WebElement> listOfProduct;
	
	@FindBy(xpath="//div[@class='cart']/ul//h3")
	List<WebElement> listOfProductName;
	
	@FindBy(xpath="//button[@class='btn btn-danger']")
	List<WebElement> listOfDeletebtn;
	
	@FindBy(xpath=" //h1[text()='No Products in Your Cart !']")
	WebElement noProductsInYourCart;
	
	@FindBy(xpath="//button[@routerlink='/dashboard/cart']/label")
	WebElement countOfProductsInCart;
	
	@FindBy(xpath="//h1[text()='My Cart']")
	WebElement myCartHeader;
	
	public CartPage() {
		PageFactory.initElements(driver, this);
	}

	public int getTotalNumberOfProductsInCart() {
		
		return listOfProduct.size();
	}
	
	public int getNumberOfProductsInCart() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // wait until badge text is NOT empty
	    wait.until(driver -> !countOfProductsInCart.getText().trim().isEmpty());

	    return Integer.parseInt(countOfProductsInCart.getText().trim());
	}


	public List<String> getlistOfProductsNameInMyCart() {
		return getElementTextList(listOfProduct);
	}

	public boolean isProductAvailableInMyCart(String productName) {
		
		return getElementTextList(listOfProductName).contains(productName);
	}

	public boolean isProductDisplayedAtTheEndOfList(String productName) {
		int lastIndex= getTotalNumberOfProductsInCart()-1;
		if(getlistOfProductsNameInMyCart().get(lastIndex).equals(productName)) {
			return true;
		}else {
			return false;
		}
	}

	public String getProductPrice(String productName) {
		String locator= String.format("//h3[text()='%s']/../following-sibling::div[@class='prodTotal cartSection']/p", productName);
		return getTextOfAnElement("XPATH",locator,false).trim();
	}

	public void clickOnRemoveProductBtn(String productName) {
		String locator = String.format
				("//h3[text()='%s']/parent::div/following-sibling::div[2]/button[@class='btn btn-danger']", productName);
		clickOnElement("XPATH",locator, true);
	}
	
	public void removeAllProductsFromCart() {
		for(WebElement e:listOfDeletebtn) {
			e.click();
		}
	}
	
	public boolean isNoProductInCartDisplayed() {
		return isElementDisplayed(noProductsInYourCart);
	}

	public void clickOnByNowBtn(String productName) {
		String locator= String.format
				("//h3[text()='%s']/../following-sibling::div[2]/button[text()='Buy Now']", productName);
		clickOnElement("XPATH",locator, true);
	}

	/*
	 * public int getProductCountOnCartMenu() {
	 * 
	 * }
	 */
	public List<String> getProductDetail(String productName) {
		List<String> productDetailsList = new ArrayList<String>();
		String locator = String.format("//h3[text()='%s']/preceding-sibling::p", productName);
		productDetailsList.add(getTextOfAnElement("XPATH",locator,true));
		productDetailsList.add(productName);
		
		locator= String.format("//h3[text()='%s']/following-sibling::p[1]", productName);
		productDetailsList.add(getTextOfAnElement("XPATH",locator,false).trim());
		
		locator= String.format("//h3[text()='%s']/following-sibling::p[2]", productName);
		productDetailsList.add(getTextOfAnElement("XPATH",locator,false).trim());
		
		productDetailsList.add(getProductPrice(productName));
		
		return productDetailsList;
		
	}
	
	public void waitForCartPageLoad() {
		waitForElementToBeVisible(myCartHeader);
	}
}
