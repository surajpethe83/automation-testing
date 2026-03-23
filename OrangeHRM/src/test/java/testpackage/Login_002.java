package testpackage;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepackage.BaseClass;
import login.LoginPage;

public class Login_002 extends BaseClass {

	@Test
	public void verifyLoginFunctionalityWithInvalidCredentails() {

		LoginPage login = new LoginPage(driver);
		login.enterUserName("invalidusername");
		login.enterPassword("invalidpassword");
		login.ClickOnLoginBtn();

		Assert.assertTrue(login.invalidCredentailsError());
	}

}
