package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import common.Oxd;
import common.Waits;
import common.WebDriverFactory;

/** PIM > Add Employee form. */
public class AddEmployeePage {

	@FindBy(name = "firstName")
	private WebElement firstName;

	@FindBy(name = "middleName")
	private WebElement middleName;

	@FindBy(name = "lastName")
	private WebElement lastName;

	@FindBy(xpath = "//input[@type='file']")
	private WebElement photographPath;

	@FindBy(xpath = "//label[normalize-space()='Employee Id']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement txtEmployeeId;

	/** "Create Login Details" toggle. The real checkbox is hidden; this span is what users click. */
	@FindBy(css = ".oxd-switch-input")
	private WebElement createLoginDetailsToggle;

	@FindBy(xpath = "//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement userName;

	@FindBy(xpath = "//label[normalize-space()='Password']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement password;

	@FindBy(xpath = "//label[normalize-space()='Confirm Password']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement cnfPassword;

	@FindBy(xpath = "//button[@type='submit' and normalize-space()='Save']")
	private WebElement saveButton;

	public AddEmployeePage() {

		PageFactory.initElements(WebDriverFactory.getDriver(), this);
	}

	/**
	 * Adds an employee with login details.
	 *
	 * @param strPhotographPath absolute path of an image to upload (see common.TestFiles)
	 * @param strUserStatus     "Enabled" or "Disabled"
	 */
	public PersonalDetailsPage verifyAddingEmployee(String strFirstName, String strMiddleName, String strLastName,
			String strPhotographPath, String strUserName, String strPassword, String strCnfPassword,
			String strUserStatus) {

		fillName(strFirstName, strMiddleName, strLastName, strPhotographPath);
		Oxd.click(createLoginDetailsToggle);
		Oxd.type(userName, strUserName);
		// Status is a pair of radio buttons labelled Enabled / Disabled.
		Oxd.click(WebDriverFactory.getDriver().findElement(
				By.xpath("//label[normalize-space()='" + strUserStatus + "']")));
		Oxd.type(password, strPassword);
		Oxd.type(cnfPassword, strCnfPassword);
		return save();
	}

	public PersonalDetailsPage verifyAddingEmployeeWithoutLogin(String strFirstName, String strMiddleName, String strLastName,
			String strPhotographPath) {

		fillName(strFirstName, strMiddleName, strLastName, strPhotographPath);
		return save();
	}

	private void fillName(String strFirstName, String strMiddleName, String strLastName, String strPhotographPath) {
		Oxd.type(firstName, strFirstName);
		Oxd.type(middleName, strMiddleName);
		Oxd.type(lastName, strLastName);
		if (strPhotographPath != null && !strPhotographPath.isEmpty()) {
			// File inputs are hidden; sendKeys still works on them, so no visibility wait here.
			photographPath.sendKeys(strPhotographPath);
		}
	}

	private PersonalDetailsPage save() {
		// The site pre-fills a "next" Employee Id, but on the shared demo site that ID is
		// often already taken ("Employee Id already exists"). Use our own unique one (max 10 chars).
		String employeeId = "T" + (System.currentTimeMillis() % 1_000_000_000L);
		WebElement idField = Waits.visible(txtEmployeeId);
		idField.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		idField.sendKeys(employeeId);

		Oxd.click(saveButton);

		// Either the employee's details page opens, or the form shows a validation error.
		By fieldError = By.cssSelector(".oxd-input-field-error-message");
		new WebDriverWait(WebDriverFactory.getDriver(), Waits.DEFAULT_TIMEOUT).until(ExpectedConditions.or(
				ExpectedConditions.urlContains("viewPersonalDetails"),
				ExpectedConditions.visibilityOfElementLocated(fieldError)));
		if (!WebDriverFactory.getDriver().getCurrentUrl().contains("viewPersonalDetails")) {
			Assert.fail("Employee was not saved: " + WebDriverFactory.getDriver().findElement(fieldError).getText());
		}

		System.out.println("EmployeeID for employee added is - " + employeeId);
		PersonalDetailsPage pdl = new PersonalDetailsPage();
		return pdl;
	}

}
