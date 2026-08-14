package seleniumPractical;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectionDDCommingUnderSelect {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement dropDown = driver.findElement(By.cssSelector("select#drop1"));
		//select class is used to perform the action on dropdown and as it is class need to create obj
		Select select = new Select(dropDown);
		
		//DeSelect is not allowed in sing selection it will throw an exception called UnSupported Operation Exception
		//select.deselectAll();
		
		//All selected options belonging to this select tag
		List<WebElement> allSelectedOptions = select.getAllSelectedOptions();
		for(WebElement allOptions:allSelectedOptions) {
			System.out.println("All selcted options are: " + allOptions.getText());
		}
		
		//First selected option in this select tag/ currently selected opt in normal select
		WebElement firstSelectedOpt = select.getFirstSelectedOption();
		System.out.println("First selected Option is:" + firstSelectedOpt.getText());
		
		//All options belongs to the select tag
		List<WebElement> allOptions = select.getOptions();
		for(WebElement options: allOptions) {
			System.out.println("All options are:" + options.getText());
		}
		
		//Is Multiple method is used to check Multiple selected is allowed if yes returns true if not returns false
		boolean b = select.isMultiple();
		System.out.println("is Multiple selction allowed " + b);
		
		//Selection Methods
		
	    select.selectByContainsVisibleText("1");
	    
	    Thread.sleep(2000);
	    
	    select.selectByIndex(2);
	    
	    Thread.sleep(2000);
	    
	    select.selectByValue("jkl");
	    
	    Thread.sleep(2000);
	    
	    select.selectByVisibleText("doc 4");
	    		
	}

}
