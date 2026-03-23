package pageobjects;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ConfigReader;

public class ProductPage {

	WebDriver driver;
	WebDriverWait wait;

	// Constants
	private static final String IMAGE_PATH = "C:\\Users\\Admin\\Downloads\\perfume.jpeg";
	private static final String Video_PATH = "C:\\Users\\Admin\\Downloads\\shortvideo.mp4";

	// Constructor
	public ProductPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	// Utility method
	private void clearAndType(WebElement element, String value) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(value);
	}

	// =================== Add Product Elements ===================

	@FindBy(xpath = "//a[@class='btn btn-blue']")
	WebElement addProductBtn;

	@FindBy(id = "name")
	WebElement productName;

	@FindBy(xpath = "//input[@type='search']")
	WebElement category;

	@FindBy(name = "shortDescription")
	WebElement productShortDescription;

	@FindBy(className = "note-editable")
	WebElement productDescription;

	@FindBy(xpath = "//img[@src='https://admin.commmerce.com/store/resources/img/upload.png']")
	WebElement uploadImg;

	@FindBy(xpath = "//img[@src='https://admin.commmerce.com/store/resources/img/vUpload.png']")
	WebElement uploadVideo;

	@FindBy(xpath = "//input[@name='sku']")
	WebElement productSku;

	@FindBy(name = "weight")
	WebElement productWeight;

	@FindBy(id = "dim_length")
	WebElement productLength;

	@FindBy(id = "dim_width")
	WebElement productWidth;

	@FindBy(id = "dim_height")
	WebElement productHeight;

	@FindBy(xpath = "//input[@placeholder='Original Price']")
	WebElement productOriginalPrice;

	@FindBy(xpath = "//input[@placeholder='Selling Price']")
	WebElement productSellingPrice;

	@FindBy(id = "add-filter")
	WebElement addFilter;

	@FindBy(xpath = "//input[@class='form-control filter-name']")
	WebElement filterName;

	@FindBy(xpath = "//input[@placeholder='Filter Values']")
	WebElement filterValue;

	@FindBy(xpath = "//form//button[text()='Save']") // More maintainable locator
	WebElement productSaveBtn;

	// =================== Actions ===================

	public void clickOnAddProductBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(addProductBtn)).click();
	}

	public void enterProductName(String parameterProductName) {
		clearAndType(productName, parameterProductName);
	}

	public void selectCategory() {
		category.sendKeys("Test category 1");
		Actions act = new Actions(driver);
		act.sendKeys(Keys.ENTER).perform();

	}

	public void enterShortDescription() {
		clearAndType(productShortDescription, "Test Product 1 short Description");
	}

	public void enterProductDescription() {
		clearAndType(productDescription, "Test Product 1 Description");
	}

	public void uploadImage() throws AWTException, InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(uploadImg)).click();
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

	public void uploadVideo() throws AWTException, InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(uploadVideo)).click();
		Thread.sleep(1000); // Allow OS dialog to load

		// Set clipboard
		String filePath = ConfigReader.get("videoPath");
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

	public void enterProductSku() {
		clearAndType(productSku, "12345");
	}

	public void enterProductWeight() {
		clearAndType(productWeight, "0.85");
	}

	public void enterProductLength() {
		clearAndType(productLength, "0.85");
	}

	public void enterProductWidth() {
		clearAndType(productWidth, "0.85");
	}

	public void enterProductHeight() {
		clearAndType(productHeight, "0.85");
	}

	public void enterProductOriginalPrice() {
		clearAndType(productOriginalPrice, "2000");
	}

	public void enterProductSellingPrice() {
		clearAndType(productSellingPrice, "1000");
	}

	public void clickOnAddFilter() {
		addFilter.click();
	}

	public void enterFilterName() {
		filterName.sendKeys("Color");
	}

	public void enterFilterValue() {
		filterValue.sendKeys("Red");
	}

	public void addFilterFunctionality() {
		clickOnAddFilter();
		enterFilterName();
		enterFilterValue();
	}

	public void clickOnProductSaveBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(productSaveBtn));
		new Actions(driver).moveToElement(productSaveBtn).click().perform();
	}

	// =================== Add Product Elements ===================
	@FindBy(xpath = "//tr[1]//button[@data-toggle='dropdown']")
	WebElement productAction;

	@FindBy(linkText =  "Delete")
	WebElement productDelete;

	@FindBy(xpath = "//button[@class='btn btn-danger delete-confirm'][text()='Delete']")
	WebElement confirmProductDelete;
	
	public void clickOnProductAction() {
		productAction.click();
	}
	
	public void clickOnDeleteProduct() {
		productDelete.click();
	}
	
	public void clickOnConfirmDeleteOnpopUp() {
		confirmProductDelete.click();
	}
}
