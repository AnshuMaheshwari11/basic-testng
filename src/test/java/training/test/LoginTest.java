package training.test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import training.base.BaseTest;
import training.pages.LoginPage;

public class LoginTest extends BaseTest{

	LoginPage loginpage;
	
	@BeforeMethod
	public void pageSetup() throws IOException {
		WebDriver driver = launchApplication();
		loginpage = new LoginPage(driver);
	}
	
	@AfterMethod
	public void closeApplication() {
		loginpage.close();
	}
	
	@Test
	public void loginWithValidCredentials() {
		String username = propertiesfile.getProperty("username");
		String password = propertiesfile.getProperty("password");
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickLoginButton();
	}
	
}
