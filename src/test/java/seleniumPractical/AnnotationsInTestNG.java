package seleniumPractical;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationsInTestNG {
	WebDriver driver;

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Before Suite");
	}

	@BeforeTest
	public void beforeTestPlan() {
		System.out.println("Before Test Plan");
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("Before Class");
	}

	@BeforeMethod
	public void beforeMethod() {
		driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		System.out.println("Before Method");
	}

	@Test
	public void verifyHomePageUrl() {
		String url = driver.getCurrentUrl();
		assertEquals(url, "https://omayo.blogspot.com/", "Url not matched");
		System.out.println("Home page title Test case verified & executed");
	}

	@Test
	public void verifyHomepageTitle() {
		String title = driver.getTitle();
		assertEquals(title, "omayo (QAFox.com)", "Title not matched");
		System.out.println("Home page URL Test case verified & executed");
	}

	@AfterMethod
	public void afterMethod() {
		if (driver != null) {
			driver.quit();
		}
		System.out.println("After Method");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("After Class");
	}

	@AfterTest
	public void afterTestPlan() {
		System.out.println("After Test Plan");
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("After Suite");
	}

}
