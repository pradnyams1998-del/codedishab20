package seleniumPractical;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadInSelenium {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

		driver.findElement(By.cssSelector("input#uploadfile")).sendKeys("E:\\My Assignments\\Assignment.pdf");
		System.out.println("File uploaded sucessfully!");
	}

}
