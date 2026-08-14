package tests;

import static org.testng.Assert.assertEquals;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import pages.HomePage;

public class VerifyMenuItems extends BaseTest {

	@Test
	public void testVerifyMenuItems() {
		driver.navigate().to(utillities.FrameworkUtil.readProperty("url"));
		HomePage homePage = new HomePage(driver);
		homePage.hoverOnBlogs();
		utillities.FrameworkUtil.waitForElementToBeVisible(driver, homePage.getBlogMenuItems());

		for (WebElement menuItems : homePage.getBlogMenuItems()) {
			assertEquals(menuItems.isDisplayed(), true, "Menu Item is not displayed: " + menuItems.getText());
		}

		System.out.println("Blog Menu Item Text: " + homePage.getBlogMenuItemText());

		List<String> expectedList = List.of("Selenium143", "SeleniumByArun", "SeleniumOneByArun", "SeleniumTwoByArun");

		assertEquals(homePage.getBlogMenuItemText(), expectedList, "Mistmatch in Blog manu list");
	}
}
