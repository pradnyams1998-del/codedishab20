package seleniumPractical;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertOrVerify {
	WebDriver driver;
	SoftAssert verify;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		verify = new SoftAssert();
	}

	@Test
	public void verifyHomePage() {
		// DropDown Verification
		List<String> expectedOptions = Arrays.asList("Older Newsletters", "doc 1", "doc 2", "doc 3", "doc 4");
		List<String> actualOptions = util.Utilities
				.getAllDropdownOptions(driver.findElement(By.cssSelector("select#drop1")));
		verify.assertEquals(actualOptions, expectedOptions, "Dropdown not hsving expected options");
		verify.assertTrue(actualOptions.containsAll(expectedOptions), "Dropdown not hsving expected options");

		// TextFeildarea Verification
		WebElement textFeild = driver.findElement(By.cssSelector("textarea#ta1"));
		verify.assertTrue(textFeild.isDisplayed(), "Text Feild is not displayed");

		// System.out.println("Code after Assertion failed");

		verify.assertFalse(!(textFeild.isDisplayed()), "Text Feild is displayed");

		verify.assertNotEquals(actualOptions,
				Arrays.asList("Older Newsletters", "doc 1", "doc 2", "doc 3", "doc 4", "doc 5"), "options are same");

		// DropDown button verification
		WebElement dropdownBtn = driver.findElement(By.cssSelector("button.dropbtn"));
		String str = dropdownBtn.getCssValue("background-color");
		System.out.println(str);
		verify.assertEquals(str, "rgba(76, 175, 80, 1)", "Gackground color is not expected");

		// Check Box Verification

		verify.assertFalse(driver.findElement(By.cssSelector("input#checkbox2")).isSelected(),
				"Blue Check box is selected");
		verify.assertAll();
	}

}
