package seleniumPractical;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AdvanceActions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		
		WebElement googleAppsLogo = driver.findElement(By.cssSelector("a[aria-label='Google apps']"));
		Actions actions = new Actions(driver);
		//actions.moveToElement(googleAppsLogo).build().perform();      //over the mouse
		//actions.contextClick(googleAppsLogo).build().perform();	     //Right click on element
		Thread.sleep(3000);
		//actions.doubleClick(googleAppsLogo).build().perform();        //Double click on element
	
		Thread.sleep(3000);
		//click on element
		WebElement textArea = driver.findElement(By.cssSelector("textarea[name='q']"));
		actions.click(textArea);
		
		//press and release keys on search text field
		actions.keyDown(textArea, Keys.SHIFT).sendKeys(textArea, "m").keyUp(textArea, Keys.SHIFT).keyUp(textArea, "m").sendKeys(textArea, "y").keyUp(textArea, "y").build().perform();

	}

}
