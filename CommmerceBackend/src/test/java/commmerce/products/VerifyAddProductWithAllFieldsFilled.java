package commmerce.products;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.TestBase;
import pageobjects.LoginPage;
import pageobjects.MenuPage;
import pageobjects.ProductPage;

public class VerifyAddProductWithAllFieldsFilled extends TestBase {

	@Test
	public void addProductAllFieldsFilledFunctionality() throws InterruptedException, AWTException {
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
		product.selectCategory();
		product.enterProductName("Test Add Product With All Fields Filled");
		product.enterShortDescription();
		product.enterProductDescription();
		product.uploadImage();
		System.out.println("✔ Product image uploaded");
		product.uploadVideo();
		System.out.println("✔ Product video uploaded");

		product.enterProductSku();
		product.enterProductWeight();
		product.enterProductLength();
		product.enterProductWidth();
		product.enterProductHeight();
		System.out.println("✔ Product weight details updated");

		product.enterProductOriginalPrice();
		product.enterProductSellingPrice();
		System.out.println("✔ Product price is added");

		product.addFilterFunctionality();
		System.out.println("✔ Product filter is added");

		product.clickOnProductSaveBtn();
		System.out.println("✔ Product saved");

		Assert.assertEquals(
				driver.findElement(By.xpath("//td[contains(normalize-space(), '12345')]")).getText(),
				"12345");
		System.out.println("✔ Product 'Test Product 1' added with all details");

		// ======= Delete Product ========================================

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
