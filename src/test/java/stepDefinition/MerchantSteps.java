package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Merchantpage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MerchantSteps {
	WebDriver driver = driverFactory.getDriver();
	Merchantpage page = new Merchantpage(driver);

	@When("User creates a new course")
	public void user_creates_a_new_course() {
		page.CreateCourse();
	}

	@Then("User will see the new course with status {string}")
	public void user_will_see_the_new_course_with_status(String status) {
		Assert.assertTrue(page.IsCourseStatusDisplayed(status), "Course status is not: " + status);
	}

	@When("User clicks the edit icon of the new course")
	public void user_clicks_the_edit_icon() {
		page.ClickEditIcon();
	}

	@When("User clicks the delete icon of the new course")
	public void user_clicks_the_delete_icon() {
		page.ClickDeleteIcon();
	}

	@Then("User will see the edit form of the new course")
	public void user_will_see_the_edit_form() {
		Assert.assertTrue(page.IsEditFormDisplayed(), "Edit form is not displayed");
	}

	@When("User updates the course overview to {string}")
	public void user_updates_the_course_overview(String text) {
		page.UpdateOverview(text);
	}

	@Then("User will see the course saved without the {string} error")
	public void user_will_see_the_course_saved(String error) {
		Assert.assertTrue(page.IsSavedWithoutError(error), "Course is not saved, application shows: " + error);
	}
}
