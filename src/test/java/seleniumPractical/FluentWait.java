package seleniumPractical;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FluentWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		
		WebElement txt = driver.findElement(By.cssSelector("div#delayedText"));
		System.out.println("Text is displayed: " + txt.isDisplayed());
		
		//FluentWait<WebDriver> fluentWait = new FluentWait<WebDriver>(driver).
	}

}
