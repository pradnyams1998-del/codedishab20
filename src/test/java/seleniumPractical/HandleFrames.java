package seleniumPractical;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleFrames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		
		//switching on frame using Index
		//driver.switchTo().frame(0);
		
		//switching to frame using ID/Name attribute
		//driver.switchTo().frame("navbar-iframe");
		
		//switching to frame using webElement/ locator
		driver.switchTo().frame(driver.findElement(By.id("navbar-iframe")));
		
		WebElement moreOptions = driver.findElement(By.cssSelector("select[aria-label='More options']"));
		Select select = new Select(moreOptions);
		select.selectByVisibleText("Share by email");
		
		//switching back to parentWindow using defaultContent()
		driver.switchTo().defaultContent();
		
		driver.findElement(By.cssSelector("#ta1")).sendKeys("back to parent Window!");
		
		
	}

}
