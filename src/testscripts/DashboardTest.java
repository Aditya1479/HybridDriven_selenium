package testscripts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.DashboardPage;

public class DashboardTest extends TestBase{
	
	
	@Test
	public void verifyItemListInsideFilterOptions() {
		List<String> expectedCategoriesList=
				new ArrayList(Arrays.asList("fashion","electronics","household"));
		login();
		
		System.out.println("STEP: Get Total number of Items in categories");
		int actualCategoriesItemList = dashBoardPage.getTotalNumberItemsInCategories();
		
		System.out.println("Verify: Number of items visible in categories");
		Assert.assertEquals(actualCategoriesItemList,3);
		
		List<String> actualCategoreyList=dashBoardPage.getCategoriesItemList();
		Assert.assertEquals(actualCategoreyList, expectedCategoriesList);
		
		System.out.println("STEP: Get Total number of Items in Sub categories");
		int actualSubCategoriesItemList= dashBoardPage.getTotalNumberItemsInSubCategories();
		
		System.out.println("Verify: Number of items visible in Search For");
		Assert.assertEquals(actualSubCategoriesItemList,5);
		
		System.out.println("STEP: Get Total number of Items in Search For");
		int actualSearchForItemList= dashBoardPage.getTotalNumberItemsinSearchFor();
		
		System.out.println("Verify: Number of items visible in categories");
		Assert.assertEquals(actualSearchForItemList,2);
	}
	
	@Test
	public void verifyFilterTest() {
		login();
		
		System.out.println("Step- User Selects the electrionics and check box under and validated that results are displayed");
		dashBoardPage.selectOptionItem("electronics");
		System.out.println("VERIFY: Option Item is Selected");
		boolean optionItemSelected= dashBoardPage.isOptionItemSelected("electronics");	
		Assert.assertTrue(optionItemSelected);
		
		System.out.println("Verify: Options are visible as per applied filter");
		int totalCards= dashBoardPage.getTotalNumberOfCards();
		Assert.assertEquals(totalCards, 1);
		//Filter is not working in the website so it always giving the 3 cards are present after applying the filter.
	}
}
