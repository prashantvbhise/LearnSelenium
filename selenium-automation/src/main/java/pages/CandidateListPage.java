package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import common.Oxd;
import common.Waits;
import common.WebDriverFactory;

public class CandidateListPage {

	@FindBy(xpath = "//button[normalize-space()='Add']")
	private WebElement addCandidateButton;

	public CandidateListPage() {

		PageFactory.initElements(WebDriverFactory.getDriver(), this);
	}

	public AddCandidatePage clickonAddCandidateButton() {

		Oxd.click(addCandidateButton);
		Waits.urlContains("/recruitment/addCandidate");
		AddCandidatePage ac = new AddCandidatePage();
		return ac;
	}
}
