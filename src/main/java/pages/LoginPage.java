package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	private Page page;
	
	//1. String locators
	private String emailId = "input#input-email";
	private String password = "input[placeholder='Password']";
	private String loginBtn = "input[value='Login']";
	private String forgotPasswordLink = "//div[@class='form-group']//a[normalize-space()='Forgotten Password']";
	private String errorMessageText = "div.alert-danger";
	
	//2. page constructor
	public LoginPage(Page page) {
		this.page = page;
	}
	
	//3. page actions/ methods
	public String getLoginPageTitle() {
		return page.title();
	}
	
	public boolean isForgotPasswordLinkVisible() {
		return page.isVisible(forgotPasswordLink);
	}
	
	public MyAccountPage doLogin(String userEmail, String userPassword) {
		page.fill(emailId, userEmail);
		page.fill(password, userPassword);
		page.click(loginBtn);
		return new MyAccountPage(page);
	}
	
	public String doLoginIncorrect(String userEmail, String userPassword) {
		page.fill(emailId, userEmail);
		page.fill(password, userPassword);
		page.click(loginBtn);
		return page.locator(errorMessageText).textContent();
	}

}
