package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import utilities.Constants;
import utilities.Elementutils;


public class Commonpage {

	private WebDriver driver;
	private Elementutils utils;

	public Commonpage(WebDriver driver) {
		this.driver = driver;
		this.utils = new Elementutils(driver);
	}

	public boolean IsTextDisplayed(String text) {
		return utils.isTextVisible(text);
	}

	public boolean IsTextGone(String text) {
		return utils.waitForInvisibility(By.xpath("//*[contains(text(),'" + text + "')]"));
	}

	public boolean IsUrlContains(String part) {
		try {
			return new WebDriverWait(driver, Duration.ofSeconds(Constants.EXPLICIT_WAIT))
					.until(ExpectedConditions.urlContains(part));
		} catch (org.openqa.selenium.TimeoutException e) {
			return false;
		}
	}

	public void ClickButton(String button) {
		utils.safeClick(By.xpath("(//button[contains(normalize-space(.),'" + button + "')])[last()]"));
	}

	
	public void ClickSidebarMenu(String menu) {
		utils.safeClick(By.xpath("(//*[self::a or self::button][normalize-space(.)='" + menu + "'])[1]"));
	}

	public void EnterInField(String label, String value) {
		utils.sendKeys(By.xpath("(//label[" + Elementutils.hasText(label) + "]/following::*[self::input or self::textarea][1])[1]"), value);
	}
}
