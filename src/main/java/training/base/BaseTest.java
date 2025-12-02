package training.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import training.utilities.PropertiesFile;

public class BaseTest {
	
	protected PropertiesFile propertiesfile = new PropertiesFile();
	
	public WebDriver launchApplication() {

		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		
		String url = null;
		url = propertiesfile.getProperty("url");
		
		driver.get(url);
		return driver;
	}
}
