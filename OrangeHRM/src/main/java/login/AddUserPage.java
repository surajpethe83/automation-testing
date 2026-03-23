package login;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddUserPage {

	WebDriver driver;
	WebDriverWait wait;

	@FindBy(xpath = "//span[text()='Admin']")
	WebElement adminBtn;

	public void clickOnAdminMenu() {
		wait.until(ExpectedConditions.elementToBeClickable(adminBtn)).click();
	}

	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	WebElement addAdminBtn;

	public void clickOnAddAdminBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(addAdminBtn)).click();

	}

	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[1]")
	WebElement selectUserRole;

	public void clickOnSelectUserRole() {
		wait.until(ExpectedConditions.elementToBeClickable(selectUserRole)).click();
	}

	@FindBy(xpath = "//div[@role='listbox']//span[text()='Admin']")
	WebElement SelectAdminRole;

	public void selectAdminRole() {
		wait.until(ExpectedConditions.elementToBeClickable(SelectAdminRole)).click();
	}

	@FindBy(xpath = "//label[text()='Employee Name']/following::input[1]")
	WebElement enterEmployeeName;

	By employeeOptions = By.xpath("//div[@role='listbox']//span");

	public void selectEmployeeName(String name) {

		// Type partial name
		wait.until(ExpectedConditions.visibilityOf(enterEmployeeName)).sendKeys(name);

		// Wait for suggestions to load
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(employeeOptions));

		// Select matching option dynamically
		List<WebElement> options = driver.findElements(employeeOptions);

		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase(name)) {
				option.click();
				break;
			}
		}
	}

	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[2]")
	WebElement selectEmployeeStatus;

	public void clickOnEmployeeStatus() {
		wait.until(ExpectedConditions.elementToBeClickable(selectEmployeeStatus)).click();
	}

	@FindBy(xpath = "//div[@role='listbox']//span[text()='Enabled']")
	WebElement SelectEmployeeEnabledStatus;

	public void selectEmployeeStatusEnabled() {
		wait.until(ExpectedConditions.elementToBeClickable(SelectEmployeeEnabledStatus)).click();
	}

	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	WebElement enterUserName;

	@FindBy(xpath = "(//input[@type='password'])[1]")
	WebElement enterPassword;

	@FindBy(xpath = "(//input[@type='password'])[2]")
	WebElement confirmPassword;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement saveBtn;

	public void enterUserName(String userName) {
		wait.until(ExpectedConditions.visibilityOf(enterUserName)).sendKeys(userName);
	}

	public void enterPassword(String password) {
		wait.until(ExpectedConditions.visibilityOf(enterPassword)).sendKeys(password);
	}

	public void confirmPassword(String confirmPassword) {
		wait.until(ExpectedConditions.visibilityOf(this.confirmPassword)).sendKeys(confirmPassword);
	}

	public void clickOnSaveBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(saveBtn)).click();
	}

	public AddUserPage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
	}
}
