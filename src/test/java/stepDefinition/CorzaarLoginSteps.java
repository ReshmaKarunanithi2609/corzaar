package stepDefinition;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.CorzaarLoginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import utilities.ConfigReader;

public class CorzaarLoginSteps {
	WebDriver driver = driverFactory.getDriver();
	CorzaarLoginpage page = new CorzaarLoginpage(driver);

	
	private static String loggedInPortal;
	private static String homeUrl;

	
	public static void markLoggedOut() {
		loggedInPortal = null;
		homeUrl = null;
	}

	
	private void resetSessionAndOpenLogin() {
		String url = ConfigReader.getValue("corzaarurl");
		driver.get(url);
		driver.manage().deleteAllCookies();
		((JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
		driver.get(url);
		markLoggedOut();
	}

	@Given("User is logged in as the {string} portal user")
	public void user_is_logged_in_as_the_portal_user(String portal) {
		if (portal.equals(loggedInPortal) && homeUrl != null) {
			driver.get(homeUrl);
			return;
		}

		resetSessionAndOpenLogin();
		Assert.assertTrue(page.IsLoginpageDisplayed(), "CORZAAR login page is not displayed");
		page.SelectPortalTab(portal);
		if (portal.equals("Admin")) {
			page.LoginAsAdmin();
		} else {
			page.LoginWithOtp();
		}
		Assert.assertTrue(page.WaitForLoginRedirect(), portal + " login is not successful");

		loggedInPortal = portal;
		homeUrl = driver.getCurrentUrl();
	}

	@Then("User will see the login page")
	public void user_will_see_the_login_page() {
		markLoggedOut();
		Assert.assertTrue(page.IsLoginpageDisplayed(), "Login page is not displayed");
	}
}
