package seleniumPractical;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebdriverMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Launch web Page
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		
		//get current URL
		String url = driver.getCurrentUrl();
		System.out.println("Current URL " + url);
		
		//get tile of the web page
		String title = driver.getTitle();
		System.out.println("Title of web page is " + title);
		
		System.out.println(" ");
		
		//get page source of (html code) last loaded page
		String pageSource = driver.getPageSource();
		System.out.println("Current page source is " + pageSource);
		
		//Quit closing every associated window
		driver.quit();
																													
	}

}
