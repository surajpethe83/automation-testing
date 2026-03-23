package pages.website;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductListPage {

    WebDriver driver;

    @FindBy(css = "mmm-product-card")
    private List<WebElement> productCards;

    public ProductListPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Wait until product cards are visible (call before using page object)
    public void waitForProductCards() {
        new org.openqa.selenium.support.ui.WebDriverWait(driver, Duration.ofSeconds(15))
            .until(d -> !productCards.isEmpty() && productCards.get(0).isDisplayed());
    }


    
    public int getProductCardsCount() {
        return productCards.size();
    }

    public WebElement getFirstProductCard() {
        return productCards.get(0);
    }

    public SearchContext getShadowRoot(WebElement host) {
        return host.getShadowRoot();
    }

    // Debug method: prints buttons inside shadow root
    public void debugShadowButtons() {
        WebElement card = getFirstProductCard();

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", card);

        SearchContext shadow = getShadowRoot(card);

        List<WebElement> buttons = shadow.findElements(By.cssSelector("button"));

        System.out.println("Buttons inside shadow root:");
        for (WebElement btn : buttons) {
            System.out.println(" - Text: '" + btn.getText() + "' | class: " + btn.getAttribute("class"));
        }
    }

    public WebElement getAddToCartButton() {
        WebElement card = getFirstProductCard();

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", card);

        SearchContext shadow = getShadowRoot(card);

        // Use exact CSS path inside shadow root
        return shadow.findElement(By.cssSelector("div.product-card div.buttons > button.add-to-cart"));
    }

    public void clickAddToCart() {
        WebElement button = getAddToCartButton();
        button.click();
    }
}
