package base;

import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import com.microsoft.playwright.Page;

import factory.PlaywrightFactory;
import pages.HomePage;
import pages.LoginPage;

public class BaseTest extends PlaywrightFactory {

	Page page;
	protected HomePage homePage;
	protected LoginPage loginPage;
	protected Properties prop; //protected so that can be accessible to child classes
	
	@BeforeTest
	public void setup() throws IOException {
		prop = init_prop();
		page = initBrowser(prop);
		homePage = new HomePage(page);
	}
	
	@AfterTest
	public void tearDown() {
		page.context().browser().close();
	}
}
