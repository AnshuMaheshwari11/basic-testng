package training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import training.base.BasePage;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver){
		super(driver);
	}
	
	
	@FindBy(xpath="//a[text()='Home']")
	WebElement hometab;
	
	@FindBy(id="name")
	WebElement name;
	
	@FindBy(id="lname")
	WebElement lastname;
	
	@FindBy(id="postaladdress")
	WebElement postaladdr;
	
	@FindBy(id="personaladdress")
	WebElement personaladdr;
	
	@FindBy(xpath="//input[@value='female']")
	WebElement gender;
	
	@FindBy(id="city")
	WebElement city;
	
	@FindBy(id="course")
	WebElement course;
	
	@FindBy(id="district")
	WebElement district;
	
	@FindBy(id="state")
	WebElement state;
	
	@FindBy(id="pincode") 
	WebElement pin;
	
	@FindBy(id="emailid") 
	WebElement email;
	
	public void clickHomeTab() {
		waitForElement(hometab);
		hometab.click();
	}
	
	public void enterName(String firstname) {
		name.sendKeys(firstname);
	}
	
	public void enterLastname(String lname) {
		lastname.sendKeys(lname);
	}
	
	public void enterPostalAddress(String postaddr) {
		postaladdr.sendKeys(postaddr);
	}
	
	public void enterPersonalAddress(String addr) {
		personaladdr.sendKeys(addr);
	}
	
	public void enterGender() {
		gender.click();
	}
	
	public void selectCity() {
		Select cityedropdown = new Select(city);
		cityedropdown.selectByVisibleText("GOA");
	}
	
	public void selectCourse() {
		Select coursedropdown = new Select(course);
		coursedropdown.selectByValue("mca");
	}
	
	public void selectDistrict() {
		Select districtdropdown = new Select(district);
		districtdropdown.selectByValue("goa");
	}
	
	public void selectState() {
		Select statedropdown = new Select(state);
		statedropdown.selectByIndex(3);
	}
	
	public void enterPin() {
		pin.sendKeys("123456");
	}
	
	public void enterEmail(String emailaddr) {
		email.sendKeys(emailaddr);
	}
}
