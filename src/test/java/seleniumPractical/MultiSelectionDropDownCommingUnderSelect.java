package seleniumPractical;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectionDropDownCommingUnderSelect {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

		WebElement MultiselectdropDown = driver.findElement(By.cssSelector("select#multiselect1"));
		Select select = new Select(MultiselectdropDown);

		// Selection Methods
		select.selectByContainsVisibleText("vo");
		Thread.sleep(2000);
		select.selectByIndex(1);
		Thread.sleep(2000);
		select.selectByValue("Hyundaix");
		Thread.sleep(2000);
		select.selectByVisibleText("Audi");
		Thread.sleep(2000);

		// All selected options belonging to this select tag
		List<WebElement> allSelectedOptions = select.getAllSelectedOptions();
		for (WebElement allOptions : allSelectedOptions) {
			System.out.println("All selected options are: " + allOptions.getText());
		}

		// First selected option in this select tag/ currently selected opt in normal
		// select
		WebElement firstSelctedOpt = select.getFirstSelectedOption();
		System.out.println("First selected option: " + firstSelctedOpt.getText());

		// All options belongs to the select tag
		List<WebElement> options = select.getOptions();
		for (WebElement allOpts : options) {
			System.out.println("All options are: " + allOpts.getText());
		}

		// Is Multiple method is used to check Multiple selected is allowed if yes
		// returns true if not returns false
		boolean b = select.isMultiple();
		System.out.println("is Multiple selection allowed: " + b);


		// DeSelect is used to deSelect the selected options
		select.deselectAll();

	}
}
