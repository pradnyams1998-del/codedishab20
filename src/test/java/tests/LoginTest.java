package tests;

import static org.testng.Assert.assertEquals;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.LoginSuccessPage;

public class LoginTest extends BaseTest {

	@Test(description = "user can login successfully with valid credencials", groups = { "smoke", "regression" })
	public void testLogin() {
		LoginPage loginPage = new LoginPage(driver);
		LoginSuccessPage loginSuccessPage = new LoginSuccessPage(driver);

		loginPage.login("admin", "admin@123");
		String actualLoginSuccessMsg = loginSuccessPage.getLoginSuccessMsg();
		assertEquals(actualLoginSuccessMsg, "Login Successfully",
				"Login Success Massage dose not match expected Value");
	}

}
