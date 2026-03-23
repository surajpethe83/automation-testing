package testpackage;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepackage.BaseClass;
import login.AddUserPage;
import login.LoginPage;
import util.Utility;

public class AddUser extends BaseClass {

	@Test
	public void verifyAddUserFunctionality() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		
		LoginPage login = new LoginPage(driver);
		login.enterUserName("Admin");
		login.enterPassword("admin123");
		login.ClickOnLoginBtn();
		AddUserPage addUser = new AddUserPage(driver);
		addUser.clickOnAdminMenu();
		addUser.clickOnAddAdminBtn();
		addUser.clickOnSelectUserRole();
		addUser.selectAdminRole();
		addUser.selectEmployeeName("Rahul Das");
		addUser.clickOnEmployeeStatus();
		addUser.selectEmployeeStatusEnabled();
		addUser.enterUserName(Utility.regenerateNameUserName());
		addUser.enterPassword("Apple@123");
		addUser.confirmPassword("Apple@123");
		addUser.clickOnSaveBtn();

		wait.until(ExpectedConditions.urlContains("viewSystemUsers"));

		String expectedURL = "viewSystemUsers";
		Assert.assertTrue(driver.getCurrentUrl().contains(expectedURL));
		
	}
}
