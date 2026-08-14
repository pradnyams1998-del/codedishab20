package seleniumPractical;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleMultipalWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		
		//Window Handling
		WebElement textArea = driver.findElement(By.cssSelector("textarea#ta1"));
		textArea.sendKeys("Welcome to selenium program");
		driver.findElement(By.cssSelector("a#selenium143")).click();
		String parentWindowHandle = driver.getWindowHandle();
		Set<String> allWindowhandles = driver.getWindowHandles();
		for(String windowHandle:allWindowhandles) {
			if(!windowHandle.equals(parentWindowHandle)) {
				driver.switchTo().window(windowHandle);
				break;
			}
		}
		driver.findElement(By.xpath("//a[text()='How to Launch Eclipse IDE?']")).click();
		driver.close();
		
		driver.switchTo().window(parentWindowHandle);
		textArea.clear();
		
		//TAB Tab Handling
		driver.findElement(By.xpath("//a[text()='Open a popup window']")).click();
		allWindowhandles = driver.getWindowHandles();
		for(String windowHandle:allWindowhandles) {
			if(!windowHandle.equals(parentWindowHandle)) {
				driver.switchTo().window(windowHandle);
				break;
			}
		}
		
		String textFromNewWindow = driver.findElement(By.xpath("//h3[text()='New Window']")).getText();
		System.out.println("text from New window is: " + textFromNewWindow);
		driver.close();
		driver.switchTo().window(parentWindowHandle);
		//driver.quit();
	}

}
