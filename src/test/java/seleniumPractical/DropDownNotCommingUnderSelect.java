package seleniumPractical;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownNotCommingUnderSelect {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		driver = new ChromeDriver();
		driver.get("https://www.hdfc.bank.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		//Alert alt = driver.switchTo().alert();
		//alt.dismiss();
		SelectOptionFromDropDown1("Credit Cards");
		System.out.println("Credit card Option is selected: " + driver.getTitle());

	}
	public static void SelectOptionFromDropDown1(String Option) throws InterruptedException{
		driver.findElement(By.cssSelector("div.homebannerwidget"));
		driver.findElement(By.cssSelector("input#products")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("div.select-btn")).click();;
		Thread.sleep(4000);
		List<WebElement> selectProductType = driver.findElements(By.cssSelector("ul.options li a"));
		for(WebElement productType:selectProductType) {
			if(productType.getText().equalsIgnoreCase(Option)) {
				productType.click();
				break;
			}
		}
	}

}
