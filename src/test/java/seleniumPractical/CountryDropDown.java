package seleniumPractical;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CountryDropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		
		WebElement registartionLink = driver.findElement(By.xpath("//a[text()='REGISTER']"));
		registartionLink.click();
		WebElement countryDropDown = driver.findElement(By.cssSelector("select[name='country']"));
		
			Select select = new Select(countryDropDown);
			List<WebElement> allOptions = select.getOptions();
			ArrayList<String> allOpt = new ArrayList<String>();
			for (WebElement elm : allOptions) {
				allOpt.add(elm.getText());
			}
			System.out.println(allOpt); 
		
	}

}
