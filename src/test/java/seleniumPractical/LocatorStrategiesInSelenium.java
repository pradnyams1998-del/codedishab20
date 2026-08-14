package seleniumPractical;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorStrategiesInSelenium {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		//using by.name locator strategy to locate search box and enter the text.
		WebElement searchTextField = driver.findElement(By.name("q"));
		searchTextField.sendKeys("search Area blog");  //sendKeys method is used to enter the text. 
		Thread.sleep(2000);
		
		searchTextField.clear();  //clear method is used to clear the text.
		
		//using by.className locator strategy to locate search box and enter the text.
		WebElement heading2 = driver.findElement(By.className("title"));
		String heading2Text = heading2.getText();
		System.out.println("Heading Text: " + heading2Text);
		
		//using by.id locator Strategy to locate female Radio button and click method is used to click the radio button
		WebElement femaleRadioButton = driver.findElement(By.id("radio2"));
		femaleRadioButton.click();
		Thread.sleep(2000);
		
		
		//using by.tagname locator to locate images on webpage and print their count
		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println("Total Images on webpage are:" + images.size());
		
		//using by.linkText locator to locate  page one link and click it
		//using getAttribute method to get the attribute associated with that element it returns in String
		WebElement pageOneLink = driver.findElement(By.linkText("Page One"));
		String url = pageOneLink.getAttribute("href");
		System.out.println("URL of page one link: " + url);
		
		//using by.partiallinkText locator to locate the Post(Atom) link and click it
		WebElement posts = driver.findElement(By.partialLinkText("Atom"));
		posts.click();
		
	}

}
