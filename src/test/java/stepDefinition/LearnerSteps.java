package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Learnerpage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LearnerSteps {
	WebDriver driver = driverFactory.getDriver();
	Learnerpage page = new Learnerpage(driver);

	@When("User opens the {string} page")
	public void user_opens_the_page(String path) {
		page.OpenPage(path);
	}

	@When("User ticks the {string} delivery format")
	public void user_ticks_the_delivery_format(String format) {
		page.TickDeliveryFormat(format);
	}

	@Then("User will see the {string} delivery format ticked")
	public void user_will_see_the_delivery_format_ticked(String format) {
		Assert.assertTrue(page.IsDeliveryFormatSelected(format), "Delivery format is not ticked: " + format);
	}

	@Then("User will see the {string} delivery format unticked")
	public void user_will_see_the_delivery_format_unticked(String format) {
		Assert.assertFalse(page.IsDeliveryFormatSelected(format), "Delivery format is still ticked: " + format);
	}

	@Then("User will see fewer programs than before the filter")
	public void user_will_see_fewer_programs() {
		Assert.assertTrue(page.IsProgramCountReduced(false), "Program count is not reduced");
	}

	@Then("User will see fewer or equal programs than before the filter")
	public void user_will_see_fewer_or_equal_programs() {
		Assert.assertTrue(page.IsProgramCountReduced(true), "Filtered program count is wrong");
	}

	@When("User resets the course filters")
	public void user_resets_the_course_filters() {
		page.ResetFilters();
	}

	@When("User opens the course {string}")
	public void user_opens_the_course(String course) {
		page.OpenCourse(course);
	}

	@When("User enrolls in the course {string}")
	public void user_enrolls_in_the_course(String course) {
		page.EnrollCourse(course);
	}

	@When("User selects the program {string}")
	public void user_selects_the_program(String course) {
		page.SelectProgram(course);
	}

	@When("User completes the lesson {string}")
	public void user_completes_the_lesson(String lesson) {
		page.CompleteLesson(lesson);
	}

	@Then("User will see the lesson {string} marked as completed")
	public void user_will_see_the_lesson_completed(String lesson) {
		Assert.assertTrue(page.IsLessonCompleted(lesson), "Lesson is not completed: " + lesson);
	}

	@When("User adds the course {string} to the cart")
	public void user_adds_the_course_to_the_cart(String course) {
		page.AddToCart(course);
	}

	@When("User removes the course {string} from the cart")
	public void user_removes_the_course(String course) {
		page.RemoveFromCart(course);
	}

	@Then("User will see the course {string} removed from the cart")
	public void user_will_see_the_course_removed(String course) {
		Assert.assertTrue(page.IsRemovedFromCart(course), "Course is still in the cart: " + course);
	}

	@When("User pays and enrolls the course {string} from the cart")
	public void user_pays_and_enrolls(String course) {
		page.PayAndEnroll(course);
	}

	@When("User searches {string} in the header search")
	public void user_searches_in_the_header(String text) {
		page.SearchInHeader(text);
	}

	@Then("User will see the certificate number required message")
	public void user_will_see_the_certificate_number_required_message() {
		Assert.assertTrue(page.IsCertificateNumberRequiredMessageShown(), "Certificate number required message is not shown");
	}
}
