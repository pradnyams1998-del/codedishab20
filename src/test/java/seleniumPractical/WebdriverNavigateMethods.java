package seleniumPractical;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebdriverNavigateMethods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		
		//it will navigate to one page to another web page.
		driver.navigate().to("https://flipkart.com");
		Thread.sleep(2000);
		
		//it will navigate to one page to another web page.
		driver.navigate().to("https://google.com");
		Thread.sleep(2000);
		
		//it will navigate to one page to another web page in backward.
		driver.navigate().back();
		Thread.sleep(2000);
		
		//it will navigate to one page to another web page in forward.
		driver.navigate().forward();
		Thread.sleep(2000);
		
		//It reloads the page
		driver.navigate().refresh();
		Thread.sleep(2000);
      
		//getWindowHandle method is used get window handle of current focused window
		String parentWindowHandle = driver.getWindowHandle();
		System.out.println("Parent Window Handle:" + parentWindowHandle);
		
		driver.switchTo().newWindow(org.openqa.selenium.WindowType.TAB).navigate().to("https://flipkart.com");
		
		//getWindowHandles method is used get the set of all open window handles.
		Set<String> allWindowHandles = driver.getWindowHandles();
		for(String windowHandles : allWindowHandles) {
			System.out.println("Window Handles: " + windowHandles);
		}
	}

}
