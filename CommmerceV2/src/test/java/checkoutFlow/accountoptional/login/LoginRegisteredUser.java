package checkoutFlow.accountoptional.login;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.testng.annotations.Test;

import base.BaseClass;

public class LoginRegisteredUser extends BaseClass {
	
	
	@Test
	public void testMethod() throws InterruptedException {

		// This Element is inside 2 nested shadow DOM.
		String cssSelectorForHost1 = ".list-layout";
		String cssSelectorForHost2 = " div:nth-child(3) > div:nth-child(1) > mmm-product-card:nth-child(1)";
		Thread.sleep(1000);
		SearchContext shadow0 = driver.findElement(By.cssSelector(".list-layout")).getShadowRoot();
		Thread.sleep(1000);
		SearchContext shadow1 = shadow0
				.findElement(By.cssSelector(" div:nth-child(3) > div:nth-child(1) > mmm-product-card:nth-child(1)"))
				.getShadowRoot();
		Thread.sleep(1000);
		shadow1.findElement(By.cssSelector(".add-to-cart")).click();

		// This Element is inside single shadow DOM.
		String cssSelectorForHost10 = "commmerce-cart-slider";
		Thread.sleep(1000);
		SearchContext shadow2 = driver.findElement(By.cssSelector("commmerce-cart-slider")).getShadowRoot();
		Thread.sleep(1000);
		shadow2.findElement(By.cssSelector(".checkout-btn")).click();

		// This Element is inside single shadow DOM.
		String cssSelectorForHost3 = "mmm-checkout-login-signup-card";
		Thread.sleep(1000);
		SearchContext shadow3 = driver.findElement(By.cssSelector("mmm-checkout-login-signup-card")).getShadowRoot();
		Thread.sleep(1000);
		shadow3.findElement(By.cssSelector(".form-input")).sendKeys("surajp@outdoinc.com");

		// This Element is inside single shadow DOM.
		String cssSelectorForHost4 = "mmm-checkout-login-signup-card";
		Thread.sleep(1000);
		SearchContext shadow4 = driver.findElement(By.cssSelector("mmm-checkout-login-signup-card")).getShadowRoot();
		Thread.sleep(1000);
		shadow4.findElement(By.cssSelector(".submit-btn")).click();

		// This Element is inside single shadow DOM.
		String cssSelectorForHost5 = "mmm-checkout-login-signup-card";
		Thread.sleep(1000);
		SearchContext shadow5 = driver.findElement(By.cssSelector("mmm-checkout-login-signup-card")).getShadowRoot();
		Thread.sleep(1000);
		shadow5.findElement(By.cssSelector("input[placeholder='Enter password']")).sendKeys("Apple@123");

		// This Element is inside single shadow DOM.
		String cssSelectorForHost6 = "mmm-checkout-login-signup-card";
		Thread.sleep(1000);
		SearchContext shadow6 = driver.findElement(By.cssSelector("mmm-checkout-login-signup-card")).getShadowRoot();
		Thread.sleep(1000);
		shadow6.findElement(By.cssSelector(".submit-btn")).click();
	}
}
