package pages;

import com.microsoft.playwright.Page;

public class HomePage {
	private Page page; //but this will give null, so we have to provide constructor
	
	//1. String locators
	private String searchField = "input[name='search']";
	private String searchIcon = "div#search button";
	private String searchedContent = "div#content h1";
	private String myAccountLink = "a[title='My Account']";
	private String loginLink = "a:text('Login')";
	
	//2. page constructor
	public HomePage(Page page) {
		this.page=page;
	}
	
	//3. page actions/ methods
	public String getHomePageTitle() {
		return page.title();
	}
	
	public String getHomePageURL() {
		return page.url();
	}
	
	public String serachProduct(String productName) {
		page.fill(searchField, productName);
		page.click(searchIcon);
		return page.textContent(searchedContent);
	}
	
	public LoginPage navigateToLoginPage() {
		page.click(myAccountLink);
		page.click(loginLink);
		return new LoginPage(page);
	}
	
	

}
