package pages.admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminLoginPage {
	
	WebDriver driver;
	
	@FindBy(xpath="//input[@name='email']")
	WebElement loginEmail;
	
	public void enterLoginEmail(String email) {
		loginEmail.sendKeys(email);
	}
	
	@FindBy(xpath="//input[@name='password']")
	WebElement loginPassword;
	
	public void enterLoginPassword(String password) {
		loginPassword.sendKeys(password);
	}
	
	@FindBy(xpath="//button[@type='button']")
	WebElement loginSignUpButton;
	
	public void clickOnSignUpBtn() {
		loginSignUpButton.click();;
	}
	
	
	@FindBy(xpath="//a[@href='https://accounts.commmerce.com/login-to-store?store=sample-store']")
	WebElement selectStore;
	
	public void selectSampleStore() {
		selectStore.click();	
	}
	
	
	@FindBy(xpath="//a[normalize-space()='Settings']")
	WebElement settingsMenu;
	
	public void clickOnSettingsMenu() {
		settingsMenu.click();
	}
	
	@FindBy(xpath="//a[normalize-space()='Configuration']")
	WebElement configurationMenu;
	
	public void clickOnConfigurationMenu() {
		configurationMenu.click();
	}
	
	
	
	
	
	
	public AdminLoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

}
