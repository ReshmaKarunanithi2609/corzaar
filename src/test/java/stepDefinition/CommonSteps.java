package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Commonpage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CommonSteps {
	WebDriver driver = driverFactory.getDriver();
	Commonpage page = new Commonpage(driver);

	@When("User clicks the {string} button")
	public void user_clicks_the_button(String button) {
		page.ClickButton(button);
	}

	@When("User opens the {string} menu")
	public void user_opens_the_menu(String menu) {
		page.ClickSidebarMenu(menu);
	}

	@When("User enters {string} in the {string} field")
	public void user_enters_in_the_field(String value, String label) {
		page.EnterInField(label, value);
	}

	@Then("User will see the text {string}")
	public void user_will_see_the_text(String text) {
		Assert.assertTrue(page.IsTextDisplayed(text), "Text is not displayed: " + text);
	}

	@Then("User will not see the text {string}")
	public void user_will_not_see_the_text(String text) {
		Assert.assertTrue(page.IsTextGone(text), "Text is still displayed: " + text);
	}

	@Then("User will see the page url contains {string}")
	public void user_will_see_the_page_url_contains(String part) {
		Assert.assertTrue(page.IsUrlContains(part), "Page url does not contain: " + part);
	}
}
