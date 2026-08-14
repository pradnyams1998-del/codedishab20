package seleniumPractical;

import java.time.Duration;
import java.util.List;

import javax.swing.text.Utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleTabulerData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get(util.Utilities.readProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	
		List<WebElement> allTableData = driver.findElements(By.cssSelector("table#table1 tbody tr td"));
		//Getting all table data
		System.out.println("All Table data: ");
		for(WebElement elm: allTableData) {
			System.out.println(elm.getText());
		}
		
		allTableData.clear();
		// getting specific Row data
		allTableData = driver.findElements(By.cssSelector("table#table1 tbody tr:nth-of-type(2) td"));
		System.out.println(" ");
		System.out.println("2nd row data: ");
		for(WebElement elm: allTableData) {
			System.out.println(elm.getText());
		
	}
		allTableData.clear();
		// getting specific column data
		allTableData = driver.findElements(By.cssSelector("table#table1 tbody tr td:nth-of-type(3)"));
		System.out.println(" ");
		System.out.println("3rd column data: ");
		for(WebElement elm: allTableData) {
			System.out.println(elm.getText());
		
	}
		allTableData.clear();
		// getting specific Cell data
		WebElement cellData = driver.findElement(By.cssSelector("table#table1 tbody tr:nth-of-type(3) td:nth-of-type(3)"));
		System.out.println(" ");
			System.out.println("Pravin's place: " + cellData.getText());
		
}
}