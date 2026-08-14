package seleniumPractical;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingInSelenium {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,-400)");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(100,0)");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(-100,0)");
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(document.body.scrollWidth,0)");
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(document.body.scrollWidth,document.body.scrollHeight)");

		// scroll till webElement get into view
		WebElement getConformationbutton = driver.findElement(By.cssSelector("input#confirm"));
		// js.executeScript("arguments[0].ScrollIntoVeiw(true);",getConformationbutton);
		// js.executeScript("arguments[0].click();", getConformationbutton);

		js.executeScript("arguments[0].scrollIntoView(true);", getConformationbutton);
		Thread.sleep(2000);
		js.executeScript("arguments[0].click();", getConformationbutton);
	}

}
