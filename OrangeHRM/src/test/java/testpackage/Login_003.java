package testpackage;

import org.testng.Assert;

import basepackage.BaseClass;
import login.LoginPage;

public class Login_003 extends BaseClass {

	public void verifyLoginFunctionalityWithValidUserNameAndInvalidPassword() {

		LoginPage login = new LoginPage(driver);
		login.enterUserName("admin");
		login.enterPassword("invalidpassword");
		login.ClickOnLoginBtn();

		Assert.assertTrue(login.invalidCredentailsError());
	}
}
