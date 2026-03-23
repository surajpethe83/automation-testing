package ui_verification;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import basepackage.BaseClass;
import login.LoginPage;

public class Broken_Links extends BaseClass {

	@Test
	public void verifyBrokenLinks() {

		LoginPage login = new LoginPage(driver);
		login.enterUserName("Admin");
		login.enterPassword("admin123");
		login.ClickOnLoginBtn();

		List<WebElement> links = driver.findElements(By.tagName("a"));
		for (WebElement link : links) {
			String url = link.getAttribute("href");

			if (url == null || url.isEmpty()) {
				System.out.println("Invalid URL: " + url);
				continue;
			}

			try {
				HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
				connection.setConnectTimeout(5000);
				connection.connect();

				int responseCode = connection.getResponseCode();
				if (responseCode >= 400) {
					System.out.println("Broken link: " + url + " - Response code: " + responseCode);
				} else {
					System.out.println("Valid link: " + url + " - Response code: " + responseCode);
				}

			} catch (Exception e) {
				System.out.println("Broken link: " + url);
			}
		}

	}

}
