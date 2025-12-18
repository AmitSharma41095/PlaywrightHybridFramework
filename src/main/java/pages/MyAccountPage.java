package pages;

import com.microsoft.playwright.Page;

public class MyAccountPage {
	private Page page;
	
	private String MyAccountText = "//h2[text()='My Account']";
	
	public MyAccountPage(Page page) {
		this.page = page;
	}
	
	public boolean verifyMyAccountPage() {
		return page.isVisible(MyAccountText);
	}

	

}