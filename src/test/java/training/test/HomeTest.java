package training.test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import training.base.BaseTest;
import training.pages.HomePage;
import training.pages.LoginPage;
import training.utilities.ScreenShot;

public class HomeTest extends BaseTest {

	LoginPage loginpage;
	HomePage  homepage;
	ScreenShot screenshot;
	
	String testname = null;
	
	@BeforeClass
	public void pageSetup() throws IOException {
		WebDriver driver = launchApplication();
		loginpage = new LoginPage(driver);
		homepage = new HomePage(driver);
		screenshot = new ScreenShot(driver);
	}
	
	@AfterMethod
	public void after() {
		screenshot.getScreenShot(testname);
	}
	
	@Test
	public void loginWithValidCredentials() {
		testname = "loginWithValidCredentials";
		String username = propertiesfile.getProperty("username");
		String password = propertiesfile.getProperty("password");
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickLoginButton();
	}
	
	@Test(dependsOnMethods="loginWithValidCredentials")
	public void fillForm() {
		testname = "fillForm";
		homepage.clickHomeTab();
		String name = propertiesfile.getProperty("username");
		homepage.enterName(name);
		String lastname = propertiesfile.getProperty("lastname");
		homepage.enterLastname(lastname);
		String postaladdr = propertiesfile.getProperty("postaladdr");
		homepage.enterPostalAddress(postaladdr);
		String personaladdr = propertiesfile.getProperty("personaladdr");
		homepage.enterPersonalAddress(personaladdr);
		homepage.enterGender();
		homepage.selectCity();
		homepage.selectCourse();
		homepage.selectDistrict();
		homepage.selectState();
		homepage.enterPin();
		String emailaddr = propertiesfile.getProperty("emailaddr");
		homepage.enterEmail(emailaddr);
	}
	
}
