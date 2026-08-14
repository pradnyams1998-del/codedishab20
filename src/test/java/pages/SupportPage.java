package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SupportPage extends BasePage{

	public SupportPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//a[text()='SUPPORT']")
	WebElement supportInput;
	
	@FindBy(css="img[src='images/home.gif']")
	WebElement backToHomeBtn;

	public void clickSupport() {
		supportInput.click();
	}
	
	public void clickBackToHome() {
		backToHomeBtn.click();
	}
}
