package testpackage;

import org.testng.Assert;
import basepackage.BaseClass;
import login.LoginPage;

public class Login_004 extends BaseClass {

	 public void verifyLoginFunctionalityWithBlackData() {
		LoginPage login = new LoginPage(driver);
			login.enterUserName("admin");
			login.enterPassword("invalidpassword");
			login.ClickOnLoginBtn();

			Assert.assertTrue(login.invalidCredentailsError());
		}
}
