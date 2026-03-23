package base;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

	protected WebDriver driver;
	
	@BeforeMethod
	public void setUpMethod() {
		
		driver = new ChromeDriver();
		 driver.get("https://sample-store.commmerce.com/products");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	
	public void openNewTab(String url) {
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get(url);
	}
	
}
