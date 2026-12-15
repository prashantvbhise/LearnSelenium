package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import common.IInvokedMethodListenerImpl;
import common.TestFiles;
import pages.LoginPage;

@Listeners(IInvokedMethodListenerImpl.class)
public class AddCandidateTest {

	/*
	 * Vacancy is left empty (""): the demo site's vacancies are created and deleted by
	 * other visitors, so "Senior QA Lead" / "Software Engineer" are usually missing.
	 * Put a vacancy name here, exactly as the dropdown shows it, to select one.
	 */

	@Test (groups = {"Sanity", "Regression"})
	public void verifyAddingQACandidate() {

		LoginPage lp= new LoginPage();
		lp.successfulLogin("Admin", "admin123")
			.clickRecruitmentLink()
				.clickonAddCandidateButton()
					.verifyAddingCandidate("Ankush", "Radhemohan", "Jome",
							"abc@def.com", "09876543211", "",
							TestFiles.path("resume.txt"),
							"Testing", "CandidateAddition");
	}
	@Test (groups = {"Sanity"})
	public void verifyAddingSoftwareEngineerCandidate() {

		LoginPage lp= new LoginPage();
		lp.successfulLogin("Admin", "admin123")
			.clickRecruitmentLink()
				.clickonAddCandidateButton()
					.verifyAddingCandidate("Radhemohan", "Nareshbhai", "Jome",
							"abc@def.com", "09876543211", "",
							TestFiles.path("resume.txt"),
							"Testing", "CandidateAddition");
	}


}
