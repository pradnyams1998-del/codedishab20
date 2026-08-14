package seleniumPractical;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		
		
		WebElement textrArea = driver.findElement(By.cssSelector("textarea[cols='30']"));
		WebElement textrArea_1 = driver.findElement(By.cssSelector("textarea#ta1"));
		
		Actions actions = new Actions(driver);
		actions.click(textrArea).keyDown(textrArea, Keys.CONTROL).keyDown(textrArea, "a").keyUp(textrArea, "a").keyDown(textrArea, "x").click(textrArea_1).keyDown(textrArea_1, "v").keyUp(textrArea_1, "v").keyUp(textrArea, Keys.CONTROL).build().perform();

		//Drag and Drop
		driver.navigate().to("https://practice.expandtesting.com/drag-and-drop#google_vignette");
		WebElement sourse = driver.findElement(By.cssSelector("div#column-a"));
		WebElement target = driver.findElement(By.cssSelector("div#column-b"));
		//Explicit wait
		//WebDriver wait = new WebDriverWait(Duration.ofSeconds(10));
		
		actions.scrollToElement(sourse);
		actions.dragAndDrop(sourse, target).build().perform();
		
	}

}
