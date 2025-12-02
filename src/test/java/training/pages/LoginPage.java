package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import training.base.BasePage;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver){
		super(driver);
	}

	@FindBy(id="email_field")
	WebElement username;
	
	@FindBy(id="password_field")
	WebElement password;
	
	@FindBy(xpath="//button[text()='Login to Account']")
	WebElement loginbutton;
	
	public void enterUsername(String name) {
		waitForElement(username);
		username.sendKeys(name);
	}
	
	public void enterPassword(String pwd) {
		password.sendKeys(pwd);
	}

	public void clickLoginButton() {
		loginbutton.click();
	}
		
	
}