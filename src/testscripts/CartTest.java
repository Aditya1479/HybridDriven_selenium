package testscripts;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CartPage;

public class CartTest extends TestBase {

	@Test
	public void verifyAddToCartfunctionality() {
		login();
		String productName="ZARA COAT 3";
		System.out.println("Step: Click on ZARA COAT 3 product Add To Cart Button");
		dashBoardPage.addToCart(productName);
		dashBoardPage.waitForAlertTobeDisappear();
		System.out.println("Step: Click on Cart Button and navigate ");
		CartPage cartPage = dashBoardPage.clickOnCartMenu();
		cartPage.waitForCartPageLoad();

		System.out.println("Step:Get Count of product added into CartMenu");
		int countOfProduct = cartPage.getNumberOfProductsInCart();
		System.out.println("verify Count should be 1");
		Assert.assertEquals(countOfProduct, 1, "Product count mismatch in cartMenu");

		System.out.println("Verify Count of Products In My Cart shoule be 1");
		countOfProduct = cartPage.getTotalNumberOfProductsInCart();
		Assert.assertEquals(countOfProduct, 1, "Product count mismatch in cartMenu");
		
		System.out.println("Verify added product is visible in My Cart");
		boolean productVisibility= cartPage.isProductAvailableInMyCart(productName);
		Assert.assertTrue(productVisibility);
	}
	@Test
	public void verifyMultipleAddToCartProductfunctionality() {
		
		///Failing while adding 2nd product to cart
		login();
		String productName1="ZARA COAT 3";
		String productName2="ADIDAS ORIGINAL";
		System.out.println("Step: Click on Add To Cart Button");
		dashBoardPage.addToCart(productName1);
		dashBoardPage.waitForAlertTobeDisappear();
		
		dashBoardPage.addToCart(productName2);
		dashBoardPage.waitForAlertTobeDisappear();
		
		System.out.println("Step: Click on Cart Button and navigate ");
		CartPage cartPage = dashBoardPage.clickOnCartMenu();
		cartPage.waitForCartPageLoad();

		System.out.println("Step:Get Count of product added into CartMenu");
		int countOfProduct = cartPage.getNumberOfProductsInCart();
		System.out.println("verify Count should be 2");
		Assert.assertEquals(countOfProduct, 2, "Product count mismatch in cartMenu");

		System.out.println("Verify Count of Products In My Cart shoule be 2");
		countOfProduct = cartPage.getTotalNumberOfProductsInCart();
		Assert.assertEquals(countOfProduct, 2, "Product count mismatch in cartMenu");
		
		System.out.println("Verify added product is visible in My Cart");
		boolean productVisibility= cartPage.isProductAvailableInMyCart(productName1);
		Assert.assertTrue(productVisibility);
		productVisibility= cartPage.isProductAvailableInMyCart(productName2);
		Assert.assertTrue(productVisibility);
	}
}
