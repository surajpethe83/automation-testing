package pageobjects;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ConfigReader;

public class CategoryPage {

	WebDriver driver;
	WebDriverWait wait;
	Actions act;

	@FindBy(xpath = "//a[@class='btn btn-blue']")
	WebElement addCategoryBtn;

	public void clickOnAddCategoryBtn() {
		addCategoryBtn.click();
	}

	@FindBy(id = "name")
	WebElement categoryName;

	public void enterCategoryName() {
		categoryName.sendKeys("Test Category 11");
	}

	@FindBy(id = "select2-category-container")
	WebElement categorySelectProduct;

	@FindBy(id = "ui-id-32")
	WebElement selectCategoryProductFromList;

	public void selectCategoryProducts() throws InterruptedException {
		 act = new Actions(driver);
	act.moveToElement(categorySelectProduct).click().sendKeys("suraj");
	Thread.sleep(3000);
	
		
	}

	@FindBy(xpath = "//div[@class='dz-default dz-message']")
	WebElement categoryBanner;

	public void clickOnCategoryBanner() throws InterruptedException, AWTException {
		wait.until(ExpectedConditions.elementToBeClickable(categoryBanner)).click();
		Thread.sleep(1000); // Allow OS dialog to load

		// Set clipboard
		String filePath = ConfigReader.get("imagePath");
		StringSelection selection = new StringSelection(filePath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

		// Simulate Ctrl+V and Enter using Robot
		Robot robot = new Robot();
		robot.delay(500);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);

		robot.delay(500);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000); // Wait for upload

	}

	@FindBy(id = "products")
	WebElement selectCategoryProducts;

	@FindBy(id = "meta-title")
	WebElement categoryMetaTitle;

	@FindBy(xpath = "//input[@data-placeholder='Meta Keywords']s")
	WebElement categoryMetaKeywords;

	@FindBy(name = "meta-description")
	WebElement categoryMetaDescription;

	@FindBy(name = "featured-image")
	WebElement categoryThumbnailImage;

	@FindBy(id = "featured")
	WebElement categoryFeatured;
	
	@FindBy(xpath ="//button[@class='btn btn-blue submit'][text()='Save']")
	WebElement saveCategory;
	
	public void clickOnSaveCategory() {
		act.moveToElement(saveCategory).click().perform();
	}

//===========  Contructor  ==========================	

	public CategoryPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Set timeout as needed
		PageFactory.initElements(driver, this);
	}

}
