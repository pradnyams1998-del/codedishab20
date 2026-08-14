package seleniumPractical;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleDropDownNotCommingUnderSelect {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		
		SelectOptionsFromDropDown("Gmail");
		System.out.println("Gmail option is selected:" + driver.getTitle());
		driver.navigate().back();
		
		SelectOptionsFromDropDown("Facebook");
		System.out.println("Facebook option is selected:" + driver.getTitle());
		driver.navigate().back();
		SelectOptionsFromDropDown("Flipkart");
		System.out.println("Flipkart option is selected:" + driver.getTitle());
	}

	public static void SelectOptionsFromDropDown(String options) throws InterruptedException {
		driver.findElement(By.cssSelector("button.dropbtn")).click();
		Thread.sleep(4000);
		List<WebElement> allopt = driver.findElements(By.cssSelector("div#myDropdown a"));
			for(WebElement opt:allopt) {
				if(opt.getText().equalsIgnoreCase(options)) {
					opt.click();
					break;
				}
		}
		
	}
}
