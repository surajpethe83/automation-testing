package commmerce.products;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.TestBase;
import pageobjects.LoginPage;
import pageobjects.MenuPage;
import pageobjects.ProductPage;

import java.awt.AWTException;

public class AddProductTest extends TestBase {

	@Test
	public void verifyAddProductFunctionality() throws InterruptedException, AWTException {
		System.out.println("=== Starting Add Product Test ===");

		LoginPage login = new LoginPage(driver);
		login.enterLoginEmail();
		login.enterLoginPassword();
		login.clickSignInButton();
		System.out.println("✔ Logged in");

		MenuPage menu = new MenuPage(driver);
		menu.clickOnCatalog();
		menu.clickOnProducts();
		System.out.println("✔ Navigated to Product Catalog");

		ProductPage product = new ProductPage(driver);
		product.clickOnAddProductBtn();
		product.enterProductName("Test Add Product");
		product.enterShortDescription();
		product.enterProductDescription();
		product.uploadImage();
		System.out.println("✔ Product image uploaded");

		product.enterProductSku();
		product.enterProductWeight();
		product.enterProductLength();
		product.enterProductWidth();
		product.enterProductHeight();

		product.enterProductOriginalPrice();
		product.enterProductSellingPrice();

		product.clickOnProductSaveBtn();
		System.out.println("✔ Product saved");

		Assert.assertEquals(
				driver.findElement(By.xpath("//td[contains(normalize-space(), '12345')]")).getText(),
				"12345");
		System.out.println("=== Add Product Test Completed ===");

//======= Delete Product ========================================

		
		product.clickOnProductAction();
		System.out.println("✔ Click on Product Action");

		product.clickOnDeleteProduct();
		System.out.println("✔ Click on Product Delete Option");

		
		product.clickOnConfirmDeleteOnpopUp();
		System.out.println("✔ Click on Confirm Product Delete Option");


		Assert.assertFalse(driver.findElement(By.xpath("//td[contains(normalize-space(), '12345')]")).isDisplayed());

		System.out.println("✔ Product is Deleted");

	}

}
