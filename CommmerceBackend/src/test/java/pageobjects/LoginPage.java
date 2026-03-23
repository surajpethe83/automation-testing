package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ConfigReader;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

	WebDriver driver;
	WebDriverWait wait;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@name='email']")
	WebElement emailField;

	@FindBy(xpath = "//input[@name='password']")
	WebElement passwordField;

	@FindBy(xpath = "//button[@type='button']")
	WebElement signInButton;

	public void enterLoginEmail() {
		emailField.sendKeys(ConfigReader.get("username"));

	}

	public void enterLoginPassword() {
		passwordField.sendKeys(ConfigReader.get("password"));

	}

	public void clickSignInButton() {
		wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
	}

	public void loginToApp() {
		enterLoginEmail();
		enterLoginPassword();
		clickSignInButton();
	}
}
