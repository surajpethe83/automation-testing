package pages.admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GuestCheckoutSettingsPage {

	WebDriver driver;

	//------------- Select Email --------------
	
	@FindBy(xpath="//input[@name='checkout-login-with'][@value='1']")
	WebElement checkoutEmail;
	
	public void selectEmail() {
		if(!checkoutEmail.isSelected()) {
			checkoutEmail.click();
		}
	}
	
	
	//------------- Select Phone  --------------
	
	@FindBy(xpath="//input[@name='checkout-login-with'][@value='2']")
	WebElement checkoutPhone;
	
	public void selectPhone() {
		if(!checkoutPhone.isSelected()) {
			checkoutPhone.click();
		}
	}
	
	//------------- Select Either (Email or Phone)  --------------
	
	@FindBy(xpath="//input[@name='checkout-login-with'][@value='3']")
	WebElement checkoutEmailPhone;
	
	public void selectEmailPhone() {
		if(!checkoutEmailPhone.isSelected()) {
			checkoutEmailPhone.click();
		}
	}
	
	
	//------------- Account will not be provided --------------
	
	@FindBy(xpath="//input[@name='account'][@value='3']")
	WebElement accountNotProvided;
	
	public void selectAccountNotProvided() {
		if(!accountNotProvided.isSelected()) {
			accountNotProvided.click();
		}
	}
	
	
	//------------- click on save settings --------------
		@FindBy(xpath="/html[1]/body[1]/div[3]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/button[1]")
		WebElement save;
		
		public void clickOnSave() {
			Actions act = new Actions(driver);
			act.moveToElement(save).click().perform();
			
//			save.click();
		}
		
	
	public GuestCheckoutSettingsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}
