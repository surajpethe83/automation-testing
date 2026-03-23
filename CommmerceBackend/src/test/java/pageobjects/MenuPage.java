package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MenuPage {
	WebDriver driver;

	@FindBy(xpath = "//a[@data-href='#catalog']")
	WebElement catalog;

	@FindBy(xpath = "//ul[@id='catalog']//a[contains(normalize-space(), 'Categories')]")
	WebElement categories;

	@FindBy(linkText = "Products")
	WebElement products;

	public void clickOnCatalog() {
		catalog.click();
	}

	public void clickOnProducts() {
		products.click();
	}

	public void clickOnCategories() {
		categories.click();
	}

	
//	============ Dashboard Menus=============
	public MenuPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}
