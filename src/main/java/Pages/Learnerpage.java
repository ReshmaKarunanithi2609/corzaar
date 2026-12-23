package Pages;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import utilities.ConfigReader;
import utilities.Constants;
import utilities.Elementutils;

public class Learnerpage {

	private WebDriver driver;
	private Elementutils utils;
	private int programsBeforeFilter;

	private By ProgramCount = By.xpath("//*[starts-with(normalize-space(.),'Showing') and contains(.,'programs') and not(*[starts-with(normalize-space(.),'Showing') and contains(.,'programs')])]");
	private By ResetBtn = By.xpath("//button[normalize-space(.)='Reset']");
	private By HeaderSearch = By.xpath("//input[contains(@placeholder,'Search courses')]");
	private By CertificateInput = By.xpath("//input[contains(@placeholder,'CERT')]");
	private By ProgramSearch = By.xpath("//input[contains(@placeholder,'Search by title')]");
	private By AddToCartBtn = By.xpath("//button[contains(normalize-space(.),'Add to Cart')]");
	private By EnrollBtn = By.xpath("//button[contains(normalize-space(.),'Enroll Immediately')]");
	private By GoToLearningBtn = By.xpath("//*[self::button or self::a][contains(normalize-space(.),'Go to My Learning Space')]");
	private By PayBtn = By.xpath("//button[contains(normalize-space(.),'& Enroll')]");

	public Learnerpage(WebDriver driver) {
		this.driver = driver;
		this.utils = new Elementutils(driver);
	}

	
	public void OpenPage(String path) {
		driver.get(ConfigReader.getValue("corzaarurl").replace("/login", "") + path);
	}

	private int ReadProgramCount() {
		Matcher m = Pattern.compile("(\\d+)").matcher(utils.getText(ProgramCount));
		return m.find() ? Integer.parseInt(m.group(1)) : 0;
	}

	private By FormatCheckbox(String format) {
		return By.xpath("(//label[contains(normalize-space(.),'" + format + "')]//input[@type='checkbox'])[1]");
	}

	public void TickDeliveryFormat(String format) {
		
		new WebDriverWait(driver, Duration.ofSeconds(Constants.EXPLICIT_WAIT)).until(d -> ReadProgramCount() > 0);
		programsBeforeFilter = ReadProgramCount();
		utils.safeClick(By.xpath("(//label[contains(normalize-space(.),'" + format + "')])[1]"));
	}

	public boolean IsDeliveryFormatSelected(String format) {
		return utils.isSelected(FormatCheckbox(format));
	}

	public boolean IsProgramCountReduced(boolean equalAllowed) {
		try {
			return new WebDriverWait(driver, Duration.ofSeconds(Constants.EXPLICIT_WAIT)).until(d -> {
				int now = ReadProgramCount();
				return equalAllowed ? now > 0 && now <= programsBeforeFilter : now < programsBeforeFilter;
			});
		} catch (org.openqa.selenium.TimeoutException e) {
			return false;
		}
	}

	public void ResetFilters() {
		utils.safeClick(ResetBtn);
	}

	public void OpenCourse(String course) {
		OpenPage("/courses");
		utils.sendKeys(ProgramSearch, course);
		String title = "//*[normalize-space(text())='" + course + "']";
		utils.safeClick(By.xpath("(" + title + "/ancestor-or-self::a | " + title
				+ "/following::*[self::a or self::button][starts-with(normalize-space(.),'Explore')])[1]"));
		utils.isAnyDisplayed(By.xpath("//h1[normalize-space(.)='" + course + "']"));
	}

	
	private boolean IsAlreadyEnrolled() {
		utils.isAnyDisplayed(By.xpath("//*[contains(text(),'Enroll Immediately') or contains(text(),'Go to My Learning Space')]"
				+ " | //button[contains(.,'Enroll Immediately')]"));
		return !driver.findElements(GoToLearningBtn).isEmpty();
	}

	public void EnrollCourse(String course) {
		OpenCourse(course);
		if (!IsAlreadyEnrolled()) {
			utils.safeClick(EnrollBtn);
			utils.waitForUrlNotToContain("/courses");
		}
	}

	public void SelectProgram(String course) {
		utils.safeClick(By.xpath("(//*[normalize-space(text())='" + course + "'])[1]"));
	}

	private By LessonText(String lesson) {
		return By.xpath("(//*[normalize-space(text())='" + lesson + "'])[1]");
	}

	public boolean IsLessonCompleted(String lesson) {
		return utils.getCssValue(LessonText(lesson), "text-decoration-line").contains("line-through");
	}


	public void CompleteLesson(String lesson) {
		if (!IsLessonCompleted(lesson)) {
			utils.safeClick(LessonText(lesson));
			new WebDriverWait(driver, Duration.ofSeconds(Constants.EXPLICIT_WAIT)).until(d -> IsLessonCompleted(lesson));
		}
	}

	public void AddToCart(String course) {
		OpenCourse(course);
		utils.safeClick(AddToCartBtn);
		utils.isTextVisible("Added to Cart");
	}

	private By CartItem(String course) {
		return By.xpath("//*[normalize-space(text())='" + course + "']");
	}

	
	public void RemoveFromCart(String course) {
		utils.safeClick(By.xpath("((//*[normalize-space(text())='" + course + "'])[1]/ancestor::div[.//button][1]//button)[last()]"));
	}

	public boolean IsRemovedFromCart(String course) {
		return utils.waitForInvisibility(CartItem(course));
	}

	public void PayAndEnroll(String course) {
		OpenCourse(course);
		if (IsAlreadyEnrolled()) {
			System.out.println(course + " is already enrolled, payment is skipped");
			return;
		}
		utils.safeClick(AddToCartBtn);
		utils.isTextVisible("Added to Cart");
		OpenPage("/cart");
		utils.safeClick(PayBtn);
		utils.waitForUrlNotToContain("/cart");
	}

	public void SearchInHeader(String text) {
		utils.sendKeys(HeaderSearch, text);
		driver.findElement(HeaderSearch).sendKeys(Keys.ENTER);
	}

	public boolean IsCertificateNumberRequiredMessageShown() {
		String message = utils.getAttribute(CertificateInput, "validationMessage");
		return message != null && !message.trim().isEmpty();
	}
}
