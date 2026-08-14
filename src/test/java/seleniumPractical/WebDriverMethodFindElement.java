package seleniumPractical;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethodFindElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		//findElement method is used to find a single webElement present on web page
		WebElement textArea = driver.findElement(By.id("ta1"));  
		textArea.sendKeys("I have found the textArea WebElement");
		
		//findElements method is used to find list of webElement present on web page
		List<WebElement> buttons = driver.findElements(By.tagName("button"));
		
		for(WebElement b:buttons) {
			System.out.println("Button text: " + b.getText() );
		}
		System.out.println("Number of Buttons Found: " + buttons.size());
	}

}
