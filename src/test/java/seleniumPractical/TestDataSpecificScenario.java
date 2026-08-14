package seleniumPractical;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import util.Utilities; 
public class TestDataSpecificScenario {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get(Utilities.readProperty("newToursUrl"));
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//a[text()='REGISTER']")).click();
		
		//calling method created in Utilities
		LinkedHashMap<Integer, List<Object>> udata = Utilities.readExcel("src/test/resources/TestCaseData/userregistration.xlsx", "urdata");
		List<Object> firstRowData = udata.get(1);
		
		driver.findElement(By.cssSelector("input[name='firstName']")).sendKeys(firstRowData.get(0).toString());
		driver.findElement(By.cssSelector("input[name='lastName']")).sendKeys(firstRowData.get(1).toString());
		driver.findElement(By.cssSelector("input[name='phone']")).sendKeys(firstRowData.get(2).toString());
		
		WebElement countryDropdown = driver.findElement(By.cssSelector("select[name='country']"));
		//calling method created in Utilities
		Utilities.selectValueFromDropDown(countryDropdown, firstRowData.get(3).toString());   
	}

}
