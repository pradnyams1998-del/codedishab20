package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(css = "span#blogsmenu")
	WebElement blogs;

	@FindBy(css = "div#cssmenu ul ul li a")
	List<WebElement> blogMenuItem;

	public void hoverOnBlogs() {
		utillities.FrameworkUtil.overOnElement(driver, blogs);
	}

	public List<WebElement> getBlogMenuItems() {
		return blogMenuItem;

	}

	public List<String> getBlogMenuItemText() {
		return utillities.FrameworkUtil.getElementstext(blogMenuItem);

	}
}
