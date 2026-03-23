package commmerce.category;

import java.awt.AWTException;

import org.testng.annotations.Test;

import base.TestBase;
import pageobjects.CategoryPage;
import pageobjects.MenuPage;

public class AddCategoryWithAllDetails extends TestBase {

	@Test
	public void verifyAddCategoryWithAllFields() throws InterruptedException, AWTException {
		
//		=============================================
		MenuPage menu = new MenuPage(driver);
		menu.clickOnCatalog();
		menu.clickOnCategories();
		
//		=============================================
		
		CategoryPage category = new CategoryPage(driver);
		category.clickOnAddCategoryBtn();
		category.enterCategoryName();
		
		category.clickOnCategoryBanner();
		category.selectCategoryProducts();
		category.clickOnSaveCategory();
		
		
	}
	
}

