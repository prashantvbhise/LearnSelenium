package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import common.Waits;
import common.WebDriverFactory;

public class LoginPage {

	/** "Required" message under an empty field. */
	private static final By FIELD_ERROR = By.cssSelector(".oxd-input-field-error-message");

	@FindBy(name = "username")
	private WebElement username;

	@FindBy(name = "password")
	private WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginButton;

	@FindBy(xpath = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
	private WebElement errorMsg;

	@FindBy(xpath = "//div[@class='orangehrm-login-forgot']")
	private WebElement forgotPasswodLink;

	public LoginPage() {

		PageFactory.initElements(WebDriverFactory.getDriver(), this);
	}

	public HomePage successfulLogin(String strUsername, String strPassword) {

		Waits.type(username, strUsername);
		Waits.type(password, strPassword);
		Waits.click(loginButton);
		// Login has finished once the browser is on the dashboard.
		Waits.urlContains("/dashboard");
		HomePage hp = new HomePage();
		return hp;
	}

	public LoginPage unsuccessfulLogin() {
		Waits.visible(username).clear();
		Waits.visible(password).clear();
		Waits.click(loginButton);
		return this;
	}

	public LoginPage wrongPassword(String strUsername, String strPassword) {
		Waits.type(username, strUsername);
		Waits.type(password, strPassword);
		Waits.click(loginButton);
		return this;
	}

	public LoginPage emptyCredential() {
		Waits.type(username, "");
		Waits.type(password, "");
		Waits.click(loginButton);
		return this;
	}

	public ResetPasswordPage clickForgotPasswordLink() {

		Waits.click(forgotPasswodLink);
		ResetPasswordPage rpp = new ResetPasswordPage();
		return rpp;
	}

	/**
	 * Checks the error shown after a failed login. OrangeHRM 5 shows either:
	 * - "Required" under each empty field (empty username/password), or
	 * - an "Invalid credentials" alert banner (wrong username/password).
	 */
	public LoginPage verifyErrorMsg() {

		new WebDriverWait(WebDriverFactory.getDriver(), Waits.DEFAULT_TIMEOUT).until(ExpectedConditions.or(
				ExpectedConditions.visibilityOf(errorMsg),
				ExpectedConditions.visibilityOfElementLocated(FIELD_ERROR)));

		List<WebElement> fieldErrors = WebDriverFactory.getDriver().findElements(FIELD_ERROR);
		if (!fieldErrors.isEmpty()) {
			for (WebElement e : fieldErrors) {
				Assert.assertEquals(e.getText(), "Required");
			}
		} else {
			Assert.assertEquals(errorMsg.getText(), "Invalid credentials");
		}
		return this;

	}
}
