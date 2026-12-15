package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import common.Oxd;
import common.Waits;
import common.WebDriverFactory;

/** Admin > Add User form. */
public class AddUserPage {

	@FindBy(xpath = "//label[normalize-space()='User Role']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text-input')]")
	private WebElement userTypeDropdown;

	@FindBy(xpath = "//label[normalize-space()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement empName;

	@FindBy(xpath = "//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement userName;

	@FindBy(xpath = "//label[normalize-space()='Status']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text-input')]")
	private WebElement userStatus;

	@FindBy(xpath = "//label[normalize-space()='Password']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement password;

	@FindBy(xpath = "//label[normalize-space()='Confirm Password']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement confirmPassword;

	@FindBy(xpath = "//button[@type='submit' and normalize-space()='Save']")
	private WebElement saveButton;

	public AddUserPage() {
		PageFactory.initElements(WebDriverFactory.getDriver(), this);
	}

	/**
	 * @param strUserTypeDropdown "Admin" or "ESS"
	 * @param strEmpName          text typed into the Employee Name box; the first matching
	 *                            employee is chosen, so a partial name works
	 * @param strUserStatus       "Enabled" or "Disabled"
	 */
	public AdminPage verifyAddUserTest(String strUserTypeDropdown, String strEmpName, String strUserName,
			String strUserStatus, String strPassword, String strConfirmPassword) {
		Oxd.select(userTypeDropdown, strUserTypeDropdown);
		String employee = Oxd.autocomplete(empName, strEmpName);
		System.out.println("Employee chosen for new user: " + employee);
		Oxd.select(userStatus, strUserStatus);
		Oxd.type(userName, strUserName);
		Oxd.type(password, strPassword);
		Oxd.type(confirmPassword, strConfirmPassword);
		Oxd.click(saveButton);
		// On success OrangeHRM returns to the user list.
		Waits.urlContains("/admin/viewSystemUsers");
		AdminPage ap = new AdminPage();
		return ap;

	}

}
