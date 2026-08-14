package seleniumPractical;

import static org.testng.Assert.assertEquals;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstTestCase {

	@Test
	public void verifyHomepageTitle() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String actualTitle = driver.getTitle();
		assertEquals(actualTitle, "omayo (QAFox.com)", "Title is not matching");
		driver.quit();
	}
	
}
