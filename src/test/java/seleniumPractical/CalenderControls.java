package seleniumPractical;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CalenderControls {
static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/#localization");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		CalenderControls.SelectFutureDateAndLocal("English", "November", "2026", "11");
		CalenderControls.SelectPastDateAndLocal("English", "January", "2026", "11");
	}

	public static void SelectFutureDateAndLocal(String local, String month, String year, String date) {
		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));
		Select select = new Select(driver.findElement(By.cssSelector("select#locale")));
		select.selectByVisibleText(local);
		
		driver.findElement(By.cssSelector("input#datepicker")).click();
		
		//Selecting month and year
		while(true) {
		String monthAndYear = driver.findElement(By.cssSelector("div.ui-datepicker-title")).getText();
		if(monthAndYear.contains(month) && monthAndYear.contains(year)) {
			break;
		}
		driver.findElement(By.xpath("//span[text()='Next']")).click();
		}
		//selecting date
		List<WebElement> dates = driver.findElements(By.cssSelector("table.ui-datepicker-calendar tbody tr td"));
		for(WebElement d:dates) {
			if(d.getText().equals(date)) {
				d.click();
				break;
			}
		}
	}
	
    public static void SelectPastDateAndLocal(String local, String month, String year, String date) {
    	//driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));
		Select select = new Select(driver.findElement(By.cssSelector("select#locale")));
		select.selectByVisibleText(local);
		
		driver.findElement(By.cssSelector("input#datepicker")).click();
		
		//Selecting month and year
		while(true) {
		String monthAndYear = driver.findElement(By.cssSelector("div.ui-datepicker-title")).getText();
		if(monthAndYear.contains(month) && monthAndYear.contains(year)) {
			break;
		}
		driver.findElement(By.xpath("//span[text()='Prev']")).click();
		}
		//selecting date
		List<WebElement> dates = driver.findElements(By.cssSelector("table.ui-datepicker-calendar tbody tr td"));
		for(WebElement d:dates) {
			if(d.getText().equals(date)) {
				d.click();
				break;
			}
		}
	}
}

