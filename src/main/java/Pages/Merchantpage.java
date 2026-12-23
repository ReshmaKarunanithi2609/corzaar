package Pages;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class Merchantpage {

	private WebDriver driver;
	private Elementutils utils;

	// Every test course starts with this name; Admin steps act only on these courses
	private static final String PREFIX = "Data Science Auto";
	private static String newCourse;

	private By NewCourseBtn = By.xpath("//button[contains(normalize-space(.),'New Course Program')]");
	private By PublishCourseBtn = By.xpath("//button[contains(normalize-space(.),'Publish Course')]");

	public Merchantpage(WebDriver driver) {
		this.driver = driver;
		this.utils = new Elementutils(driver);
	}

	// Row of the course created in this run (or the latest automation course, if run separately)
	public static String CourseRow() {
		if (newCourse != null) {
			return "(//tr[.//*[normalize-space(text())='" + newCourse + "']])[1]";
		}
		return "(//tr[.//*[starts-with(normalize-space(text()),'" + PREFIX + "')]])[last()]";
	}

	public static String CourseName() {
		return newCourse != null ? newCourse : PREFIX;
	}

	public void CreateCourse() {
		String name = PREFIX + " " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMHHmmss"));
		utils.safeClick(By.xpath("(//*[self::a or self::button][normalize-space(.)='Course Studio'])[1]"));
		utils.safeClick(NewCourseBtn);
		utils.sendKeys(Field("Course Title"), name);
		utils.sendKeys(Field("Tuition Fee"), "4999");
		utils.sendKeys(Field("Program Duration"), "3 Months");
		utils.sendKeys(Field("Course Overview"), "Learned 15+ topics in Data science");
		utils.safeClick(PublishCourseBtn);
		newCourse = name;
		if (!utils.isTextVisible("Course Created")) {
			throw new IllegalStateException("Course was not created: " + name);
		}
	}

	private By Field(String label) {
		return By.xpath("(//label[" + Elementutils.hasText(label) + "]/following::*[self::input or self::textarea][1])[1]");
	}

	public boolean IsCourseStatusDisplayed(String status) {
		return utils.isAnyDisplayed(By.xpath(CourseRow() + "//*[normalize-space(text())='" + status + "']"));
	}

	
	public void ClickEditIcon() {
		utils.safeClick(By.xpath("(" + CourseRow() + "//button)[1]"));
	}

	public void ClickDeleteIcon() {
		utils.safeClick(By.xpath("(" + CourseRow() + "//button)[last()]"));
	}

	public boolean IsEditFormDisplayed() {
		return utils.isTextVisible("Edit " + CourseName());
	}

	public void UpdateOverview(String text) {
		utils.sendKeys(Field("Course Overview"), text);
	}

	public boolean IsSavedWithoutError(String error) {
		By errorText = By.xpath("//*[contains(text(),'" + error + "')]");
		By saveBtn = By.xpath("//button[contains(normalize-space(.),'Save Changes')]");
		try {
			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(utilities.Constants.EXPLICIT_WAIT))
					.until(d -> !d.findElements(errorText).isEmpty() || d.findElements(saveBtn).isEmpty());
		} catch (org.openqa.selenium.TimeoutException e) {
			return false;
		}
		return driver.findElements(errorText).isEmpty();
	}
}
