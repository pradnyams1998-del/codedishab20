package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

	public RegistrationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(css = "select[name='country']")
	WebElement countryDropdown;

	public List<String> getAllOptionsFromCountryDropdown() {
		return utillities.FrameworkUtil.getAllDropdownOptions(countryDropdown);
	}

	public WebElement getCountryDropdown() {
		return countryDropdown;
	}
}
