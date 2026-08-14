package seleniumPractical;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		
		//locating alert and clicking on it.
		driver.findElement(By.cssSelector("input#prompt")).click();
		Alert alt = driver.switchTo().alert();
		//sending text on alert if it having text area 
		alt.sendKeys("AlertBox");
		//getting text visible on alert
		String alerttext = alt.getText();
		System.out.println("text on alert is: " + alerttext);
		
		//alt.accept(); //for positive action
		alt.dismiss(); // for negative action
		
	}

}
