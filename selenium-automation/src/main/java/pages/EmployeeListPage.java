package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import common.Oxd;
import common.Waits;
import common.WebDriverFactory;

public class EmployeeListPage {

	@FindBy(xpath = "//button[normalize-space()='Add']")
	private WebElement addEmployeeButton;

	public EmployeeListPage() {

		PageFactory.initElements(WebDriverFactory.getDriver(), this);
	}

	public AddEmployeePage clickonAddEmployeeButton() {

		Oxd.click(addEmployeeButton);
		Waits.urlContains("/pim/addEmployee");
		AddEmployeePage ae = new AddEmployeePage();
		return ae;
	}
}
