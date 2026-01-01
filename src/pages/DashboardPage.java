package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.ControlActions;

public class DashboardPage extends ControlActions{
	
	
		@FindBy(xpath="//section[@id='sidebar']//h6[text()='Categories']/following-sibling::div[not(@id='orange')]/label")
		List<WebElement> categoriesElementList;
		
		@FindBy(xpath="//section[@id='sidebar']//h6[text()='Sub Categories']/following-sibling::div[not(@id='orange')]/label")
		List<WebElement> SubcategoriesElementList;
		
		@FindBy(xpath="  //section[@id='sidebar']//h6[text()='Search For']/following-sibling::div[not(@id='orange')]/label")
		List<WebElement> SearchForElementList;
		
		@FindBy(xpath="//div[@class='card']")
		List<WebElement> listOfCards;
		
		@FindBy(xpath="//button[@class='btn btn-custom' and contains(text(),\"Cart\")]")
		WebElement cartBtn;
		
		@FindBy(xpath="//div[text()=' Product Added To Cart ']")
		WebElement Alert;
		
		@FindBy(css = ".ngx-spinner-overlay")
		WebElement spinnerOverlay;
		
		private CartPage cartPage;
		public DashboardPage() {
			PageFactory.initElements(driver, this);
			cartPage= new CartPage();
		}
		
		public int getTotalNumberItemsInCategories() {
			return categoriesElementList.size();
		}
		
		public List<String> getCategoriesItemList(){
			/*
			 * List<String> categoriesItemTextList = new ArrayList<String>(); for(WebElement
			 * item :categoriesElementList) { categoriesItemTextList.add(item.getText()); }
			 * return categoriesItemTextList;
			 */
			return getElementTextList(categoriesElementList);
		}
		
		
		public int getTotalNumberItemsInSubCategories() {
			return SubcategoriesElementList.size();
		}
		
		public List<String> getSubCategoriesItemList(){
			/*
			 * List<String> SubcategoriesItemTextList = new ArrayList<String>();
			 * for(WebElement item :SubcategoriesElementList) {
			 * SubcategoriesItemTextList.add(item.getText()); } return
			 * SubcategoriesItemTextList;
			 */
			return getElementTextList(SubcategoriesElementList);
		}
		
		public int getTotalNumberItemsinSearchFor() {
			return SearchForElementList.size();
		}
		
		public List<String> getSearchForItemList(){
			/*
			 * List<String> SearchForItemTextList = new ArrayList<String>(); for(WebElement
			 * item :SearchForElementList) { SearchForItemTextList.add(item.getText()); }
			 * return SearchForItemTextList;
			 */
			return getElementTextList(SearchForElementList);
		}
		
		public void selectOptionItem(String itemName) {
			String locatorValue= String.format("(//label[text()='%s'])[2]/preceding-sibling::input", itemName);
			//WebElement e = getElement("XPATH", locatorValue, true);
			clickOnElement("XPATH",locatorValue, true);
		}
		
		public boolean isOptionItemSelected(String itemName) {
			String locatorValue= String.format("(//label[text()='%s'])[2]/preceding-sibling::input", itemName);
			return getElement("XPATH",locatorValue,false).isSelected();	
		}
		
		public int getTotalNumberOfCards() {
			return listOfCards.size();
		}
		
		//added CartPage return type as when user click on addToCart button need to shift to Cart Page to perform actions.
		public void addToCart(String productName) {

		    String addToCartLocator =
		        String.format("//b[text()='%s']/parent::h5/following-sibling::button[text()=' Add To Cart']",
		                      productName);

		    // wait spinner before clicking
		    waitForSpinnerToDisappear();

		    clickOnElement("XPATH", addToCartLocator, true);

		    // wait spinner after clicking
		    waitForSpinnerToDisappear();
		}

		
		public void waitForAlertTobeDisappear() {
			waitForElementToBeInvisible(Alert);
		}
		
		public CartPage clickOnCartMenu() {
			clickOnElement(cartBtn,true);
			
			return cartPage;
		}
		public void waitForSpinnerToDisappear() {
		    waitForElementToBeInvisible(spinnerOverlay);
		}

}
