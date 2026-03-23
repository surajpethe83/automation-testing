package testpackage;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepackage.BaseClass;
import login.LoginPage;


public class Login_001 extends BaseClass{

	@Test
	public void verifyLoginFunctionalityWithValidCredentails() {
		
		LoginPage login = new LoginPage(driver);
		login.enterUserName("Admin");
		login.enterPassword("admin123");
		login.ClickOnLoginBtn();
		
		String actualURL = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		Assert.assertEquals(driver.getCurrentUrl(), actualURL);
		
	}
	
	
}
