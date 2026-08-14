package seleniumPractical;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement textAreaFeild = driver.findElement(By.cssSelector("textarea#ta1"));
		System.out.println("Accessible name: " + textAreaFeild.getAccessibleName());
		System.out.println("Aria Role: " + textAreaFeild.getAriaRole());
		
		//Using this Method to simulate typing into an Element which may set its value.
		textAreaFeild.sendKeys("I have Found Text Area Feild.");
		
		Thread.sleep(3000);
		
		//Using this method to clear the Text.
		textAreaFeild.clear();
		
		//Using this method to click the button.
		WebElement alertDemoButton = driver.findElement(By.cssSelector("input#alert1"));
		alertDemoButton.click();
		
		Thread.sleep(3000);
		
		//To close the alert.
		driver.switchTo().alert().accept();
		
		//Using this method to get the value of the given attribute of the element
		String rowsOfAtrribute = textAreaFeild.getAttribute("rows");
		System.out.println("Rows of Atrribute: " + rowsOfAtrribute);
		
		//Using this method to get the location of element on the webPage
		Point p = textAreaFeild.getLocation();
		System.out.println("X coordinate: " + p.getX());
		System.out.println("y coordinate: " + p.getY());
		
		//Using this method to get the Height and width of element/size of element
		Rectangle t=textAreaFeild.getRect();
		System.out.println("Heigth: " + t.getHeight());
		System.out.println("Width: " + t.getWidth());
		
		//using this method to get the screenshot of the element
		File file = textAreaFeild.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file,new File("src/test/resources/Screenshot/textAreaFeild.png"));
		
		
		//using this method to get the tagName of the element
		String tagName = textAreaFeild.getTagName();
		System.out.println("Tag Name is: " + tagName);
		
		//Using this method to get the text visible on webElement 
		String textOnButton = driver.findElement(By.cssSelector("#but2")).getText();
		System.out.println("text visible on Button 2 is: " + textOnButton);
		
		//isEnabled method is used to check the element is enabled on webPage if enabled it returns true else false
		System.out.println("Button 2 is enabled: " + driver.findElement(By.cssSelector("#but2")).isEnabled());
		System.out.println("Button 1 is enabled: " + driver.findElement(By.cssSelector("#but1")).isEnabled());
		
		//isDisplayed method is used to check the element is Displayed on webPage if Displayed it returns true else false
		System.out.println("Delayed text is visible on UI: " + driver.findElement(By.cssSelector("#delayedText")).isDisplayed());
		Thread.sleep(10000);
		System.out.println("Delayed text is visible on UI: " + driver.findElement(By.cssSelector("#delayedText")).isDisplayed());
		
		//isSelected radio Button
		System.out.println("Bike radio button is selected: " + driver.findElement(By.cssSelector("input[value='Bike']")).isSelected());
		System.out.println("Bicycle radio button is selected: " + driver.findElement(By.cssSelector("input[value='Bicycle']")).isSelected());
		
		//isSelected CheckBox
		System.out.println("laptop CheckBox is selected: " + driver.findElement(By.cssSelector("input[value='Laptop']")).isSelected());
		System.out.println("Book CheckBox is selected: " + driver.findElement(By.cssSelector("input[value='Book']")).isSelected());
		
		
	}

}
