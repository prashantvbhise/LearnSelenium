package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import common.Oxd;
import common.Waits;
import common.WebDriverFactory;

/** Recruitment > Candidates > Add Candidate form. */
public class AddCandidatePage {

	@FindBy(name = "firstName")
	private WebElement firstName;

	@FindBy(name = "middleName")
	private WebElement middleName;

	@FindBy(name = "lastName")
	private WebElement lastName;

	@FindBy(xpath = "//label[normalize-space()='Email']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement emailId;

	@FindBy(xpath = "//label[normalize-space()='Contact Number']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement contactNo;

	@FindBy(xpath = "//label[normalize-space()='Vacancy']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text-input')]")
	private WebElement jobVacancyDrpd;

	@FindBy(xpath = "//input[@type='file']")
	private WebElement candidateResume;

	@FindBy(xpath = "//label[normalize-space()='Keywords']/ancestor::div[contains(@class,'oxd-input-group')]//input")
	private WebElement candidateKeyword;

	@FindBy(xpath = "//label[normalize-space()='Notes']/ancestor::div[contains(@class,'oxd-input-group')]//textarea")
	private WebElement addComment;

	/** The real checkbox is hidden; this span is what users click. */
	@FindBy(xpath = "//label[normalize-space()='Consent to keep data']/ancestor::div[contains(@class,'oxd-input-group')]//span[contains(@class,'oxd-checkbox-input')]")
	private WebElement consentCheckbox;

	@FindBy(xpath = "//button[@type='submit' and normalize-space()='Save']")
	private WebElement saveButton;

	public AddCandidatePage() {

		PageFactory.initElements(WebDriverFactory.getDriver(), this);
	}

	/**
	 * @param strJobVaccancy vacancy name exactly as shown in the dropdown, or empty to leave
	 *                       it unset (Vacancy is optional, and the demo site's vacancies change)
	 * @param strResumePath  absolute path of a .txt/.pdf/.doc(x)/.odt/.rtf file, or empty
	 *
	 * Date of Application is left at its default (today).
	 */
	public CandidateListPage verifyAddingCandidate(String strFirstName, String strMiddleName, String strLastName,
			String strEmailId, String strContactNo, String strJobVaccancy, String strResumePath, String strKeyword,
			String strAddComment) {
		Oxd.type(firstName, strFirstName);
		Oxd.type(middleName, strMiddleName);
		Oxd.type(lastName, strLastName);
		if (strJobVaccancy != null && !strJobVaccancy.isEmpty()) {
			Oxd.select(jobVacancyDrpd, strJobVaccancy);
		}
		Oxd.type(emailId, strEmailId);
		Oxd.type(contactNo, strContactNo);
		if (strResumePath != null && !strResumePath.isEmpty()) {
			// File inputs are hidden; sendKeys still works on them, so no visibility wait here.
			candidateResume.sendKeys(strResumePath);
		}
		Oxd.type(candidateKeyword, strKeyword);
		Oxd.type(addComment, strAddComment);
		Oxd.click(consentCheckbox);
		Oxd.click(saveButton);
		// On success OrangeHRM opens the new candidate's profile: /recruitment/addCandidate/{id}
		Waits.urlMatches("/recruitment/addCandidate/\\d+");
		System.out.println("Candidate added: " + WebDriverFactory.getDriver().getCurrentUrl());
		CandidateListPage cl = new CandidateListPage();
		return cl;

	}

}
