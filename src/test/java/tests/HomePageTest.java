package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTest;
import constants.AppConstants;

public class HomePageTest extends BaseTest {
	
	@Test
	public void homePageTitleTest() {
		System.out.println("HomePageTest : homePageTitleTest started ......");
		Assert.assertEquals(homePage.getHomePageTitle(), AppConstants.HOME_PAGE_TITLE);
	}
	
	@Test
	public void homePageURLTest() {
		System.out.println("HomePageTest : homePageURLTest started ......");
		Assert.assertEquals(homePage.getHomePageURL(), prop.getProperty("url"));
	}
	
	@DataProvider
	public Object[][] getProductData() {
		return new Object[][] { {"Macbook"}, {"Samsung"}, {"iMac"}};
	}
	
	@Test(dataProvider = "getProductData")
	public void searchTest(String productName) {
		System.out.println("HomePageTest : searchTest started ......");
		System.out.println("Product Name = "+ productName);
		Assert.assertEquals(homePage.serachProduct(productName), "Search - "+productName);
	}
}
