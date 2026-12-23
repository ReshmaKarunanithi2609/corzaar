package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class CorzaarLoginpage {

	private Elementutils utils;

	private By AutoFillBtn = By.xpath("//button[contains(normalize-space(.),'Auto-Fill')]");
	private By SendCodeBtn = By.xpath("//button[starts-with(normalize-space(.),'Send') or contains(.,'Passcode') or (@type='submit' and ancestor::form)]");
	private By OtpInput = By.xpath("//label[" + Elementutils.hasText("6-digit") + " or " + Elementutils.hasText("2fa") + "]/following::input[1]");
	private By VerifyBtn = By.xpath("//button[contains(normalize-space(.),'Verify &') or (@type='submit' and ancestor::form and not(contains(.,'Send')))]");
	private By AdminAuthBtn = By.xpath("//button[contains(normalize-space(.),'Authenticate Super-Admin')]");
	private By AdminAuthorizeBtn = By.xpath("//button[contains(normalize-space(.),'Authorize Administrative Session')]");

	public CorzaarLoginpage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}

	private By PortalTab(String portal) {
		return By.xpath("//button[normalize-space(.)='" + portal + "']");
	}

	public boolean IsLoginpageDisplayed() {
		return utils.isDisplayed(PortalTab("Learner"));
	}

	public void SelectPortalTab(String portal) {
		utils.safeClick(PortalTab(portal));
	}


	public void LoginWithOtp() {
		utils.safeClick(AutoFillBtn);
		utils.safeClick(SendCodeBtn);
		WaitForStep(OtpInput, "OTP box did not open after clicking the send code button");
		FillOtp();
		utils.safeClick(VerifyBtn);
	}


	public void LoginAsAdmin() {
		utils.safeClick(AutoFillBtn);
		utils.safeClick(AdminAuthBtn);
		WaitForStep(OtpInput, "2FA code box did not open for admin");
		FillOtp();
		utils.safeClick(AdminAuthorizeBtn);
	}


	private void FillOtp() {
		utils.safeClick(AutoFillBtn);
		String otp = utils.getAttribute(OtpInput, "value");
		if (otp == null || otp.isBlank()) {
			utils.sendKeys(OtpInput, "123456");
		}
	}

	
	private void WaitForStep(By locator, String message) {
		if (!utils.isAnyDisplayed(locator)) {
			StringBuilder buttons = new StringBuilder();
			utils.findAll(By.tagName("button")).forEach(b -> buttons.append("[").append(b.getText()).append("] "));
			throw new IllegalStateException(message + ". Buttons on the page: " + buttons);
		}
	}

	public boolean WaitForLoginRedirect() {
		return utils.waitForUrlNotToContain("/login");
	}
}
