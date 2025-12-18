package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import constants.AppConstants;
import pages.LoginPage;
import pages.MyAccountPage;

public class LoginPageTest extends BaseTest {
	
	@Test(priority = 1)
	public void loginPageNavigateTest() {
		System.out.println("LoginPageTest : loginPageNavigateTest started ......");
		loginPage = homePage.navigateToLoginPage();
		String loginPageTitle = loginPage.getLoginPageTitle();
		System.out.println("Login Page title :: "+ loginPageTitle);
		Assert.assertEquals(loginPageTitle, AppConstants.LOGIN_PAGE_TITLE);
	}
	
	@Test(priority = 2)
	public void forgotPassowrdLinkTest() {
		System.out.println("LoginPageTest : forgotPassowrdLinkTest started ......");
		loginPage = homePage.navigateToLoginPage();
		Assert.assertTrue(loginPage.isForgotPasswordLinkVisible());
	}
	
	@Test(priority = 4)
	public void loginTest_positive() {
		System.out.println("LoginPageTest : loginTest_positive started ......");
		loginPage = homePage.navigateToLoginPage();
		MyAccountPage myAccountPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
		Assert.assertTrue(myAccountPage.verifyMyAccountPage());
	}
	
	@Test(priority = 3)
	public void loginTest_negative() {
		System.out.println("LoginPageTest : loginTest_negative started ......");
		loginPage = homePage.navigateToLoginPage();
		String errorMessage = loginPage.doLoginIncorrect("test", "12345");
		System.out.println("Error message :: "+ errorMessage);
		Assert.assertEquals(errorMessage, AppConstants.INCORRECT_LOGIN_MSG);
	}

}
