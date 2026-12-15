package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import common.Oxd;
import common.Waits;
import common.WebDriverFactory;

/** Admin > User Management > Users (the system user list). */
public class AdminPage {

	@FindBy(xpath = "//button[normalize-space()='Add']")
	private WebElement addUserButton;

	@FindBy(xpath = "//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement searchByUserName;

	@FindBy(xpath = "//button[@type='submit' and normalize-space()='Search']")
	private WebElement searchBtn;

	/** "(N) Records Found" / "No Records Found" above the table. */
	@FindBy(xpath = "//div[contains(@class,'orangehrm-horizontal-padding')]//span[contains(normalize-space(),'Found')]")
	private WebElement recordCount;

	public AdminPage() {

		PageFactory.initElements(WebDriverFactory.getDriver(), this);
	}

	public AddUserPage clickonAddUserButton() {

		Oxd.click(addUserButton);
		Waits.urlContains("/admin/saveSystemUser");
		AddUserPage au = new AddUserPage();
		return au;
	}

	/**
	 * Searches the user list by username and asserts that a row with the expected
	 * username is shown.
	 */
	public AdminPage verifyAddedUserPresentOrNot(String strSearchByUserName, String strSearchResult) {
		Waits.urlContains("/admin/viewSystemUsers");
		Oxd.type(searchByUserName, strSearchByUserName);
		Oxd.click(searchBtn);

		// Username is the second cell of each row (after the checkbox).
		By matchingRow = By.xpath("//div[@class='oxd-table-card']//div[@role='cell'][2][normalize-space()='"
				+ strSearchResult + "']");
		try {
			new WebDriverWait(WebDriverFactory.getDriver(), Waits.DEFAULT_TIMEOUT)
					.pollingEvery(Duration.ofMillis(250))
					.until(ExpectedConditions.visibilityOfElementLocated(matchingRow));
		} catch (TimeoutException e) {
			Assert.fail("User '" + strSearchResult + "' not found after searching for '" + strSearchByUserName
					+ "'. Page shows: " + recordCount.getText());
		}
		System.out.println("Found user: " + strSearchResult + " - " + recordCount.getText());
		return this;
	}
}
