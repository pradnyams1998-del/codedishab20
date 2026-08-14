package seleniumPractical;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PriorityInSelenium {
	WebDriver driver;
	@BeforeMethod
	public void beforeMethod() {
		driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		System.out.println("Before Method");
	}

	@Test(priority = -3)
	public void verifyHomePageUrl() {
		String url = driver.getCurrentUrl();
		assertEquals(url, "https://omayo.blogspot.com/", "Url not matched");
		System.out.println("Home page title Test case verified & executed");
	}

	@Test(priority = 2)
	public void verifyHomepageTitle() {
		String title = driver.getTitle();
		assertEquals(title, "omayo (QAFox.com)", "Title not matched");
		System.out.println("Home page URL Test case verified & executed");
	}
	@Test(priority = 1)
	public void verifyPageOneLink() {
		WebElement pageOneLink = driver.findElement(By.linkText("Page One"));
		assertTrue(pageOneLink.isEnabled(), "Page One link is not Enabled");
		System.out.println("Verify page one link test case is verified & executed");
	}

	@AfterMethod
	public void afterMethod() {
		if (driver != null) {
			driver.quit();
		}
		System.out.println("After Method");
	}


}
