package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	
	
	@FindBy(xpath="//input[@name='username']")
	private WebElement userName;
	
	public void enterUserName(String userName3) {
		userName.sendKeys(userName3);
	}
	
	public boolean userNameRequiedError() {
		return driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")).isDisplayed();
	}
	
	
	@FindBy(xpath="//input[@name='password']")
	private WebElement password;
	
	public void enterPassword(String passwordp) {
		password.sendKeys(passwordp);
	}
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement loginBtn;
	
	public void ClickOnLoginBtn() {
		loginBtn.click();
	}
	
	
	public boolean invalidCredentailsError() {
		return driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")).isDisplayed();
	}
	
	public LoginPage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}

}
