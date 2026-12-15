package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import common.Waits;
import common.WebDriverFactory;

/** "Forgot your password?" page: /auth/requestPasswordResetCode */
public class ResetPasswordPage {

	@FindBy(name = "username")
	private WebElement resetForUserName;

	@FindBy(xpath = "//button[@type='submit' and normalize-space()='Reset Password']")
	private WebElement resetPasswordbtn;

	@FindBy(xpath = "//button[@type='button' and normalize-space()='Cancel']")
	private WebElement cancelBtn;

	public ResetPasswordPage() {

		PageFactory.initElements(WebDriverFactory.getDriver(), this);
	}

	public ResetPasswordPage verifyResetPassword(String strResetForUserName) {

		Waits.type(resetForUserName, strResetForUserName);

		Waits.click(resetPasswordbtn);

		// Confirmation page: /auth/sendPasswordReset
		Waits.urlContains("/auth/sendPasswordReset");

		return this;
	}

	public LoginPage verifyCancellingReset() {

		Waits.click(cancelBtn);

		Waits.urlContains("/auth/login");

		LoginPage lp = new LoginPage();

		return lp;
	}

}
