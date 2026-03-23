package checkoutFlow;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base.BaseClass;

public class OnlyGuestCheckoutTestWithOutOTP extends BaseClass {

	@Test
	public void testAddToCartButtonInShadowDOM() {

	   

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    // STEP 1 — Find mmm-data-source
	    WebElement dataSource = wait.until(d ->
	        (WebElement) js.executeScrpt("return document.querySelector('mmm-data-source');")
	    );

	    // Wait for shadowRoot + product cards
	    WebElement productCard = wait.until(d ->
	        (WebElement) js.executeScript(
	            "return arguments[0].shadowRoot && " +
	            "arguments[0].shadowRoot.querySelector('mmm-product-card');",
	            dataSource
	        )
	    );

	    // STEP 2 — productInfo inside productCard shadowRoot
	    WebElement productInfo = wait.until(d ->
	        (WebElement) js.executeScript(
	            "return arguments[0].shadowRoot && " +
	            "arguments[0].shadowRoot.querySelector('.product-info');",
	            productCard
	        )
	    );

	    // STEP 3 — Add to cart button
	    WebElement addToCart = wait.until(d ->
	        (WebElement) js.executeScript(
	            "return arguments[0].querySelector('button.add-to-cart');",
	            productInfo
	        )
	    );

	    js.executeScript("arguments[0].click();", addToCart);
	}


}
