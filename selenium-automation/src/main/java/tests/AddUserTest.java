package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import common.IInvokedMethodListenerImpl;
import pages.LoginPage;

@Listeners(IInvokedMethodListenerImpl.class)
public class AddUserTest  {

	/** Usernames must be unique on the demo site, so each run adds a suffix. */
	private static String unique(String base) {
		return base + System.currentTimeMillis() % 1_000_000;
	}

	/**
	 * Employee Name is an autocomplete over existing employees, and the demo site's
	 * employees change, so we type a common letter and take the first suggestion.
	 */
	private static final String EMPLOYEE_HINT = "a";

	@Test (groups = {"Sanity", "Regression"})
	public void verifyAdduserEss() {

		String newUser = unique("Karinapatel");
		LoginPage lp = new LoginPage();

		lp.successfulLogin("Admin", "admin123")
			.clickAdminLinks()
				.clickonAddUserButton()
					.verifyAddUserTest("ESS", EMPLOYEE_HINT, newUser,
							"Enabled", "Ninapatel123", "Ninapatel123")
						.verifyAddedUserPresentOrNot(newUser, newUser);
	}

	//@Test (groups = {"Sanity"})
	public void verifyAdduserAdmin() {

		String newUser = unique("Ninapatel");
		LoginPage lp = new LoginPage();

		lp.successfulLogin("Admin", "admin123").clickAdminLinks().clickonAddUserButton().verifyAddUserTest("Admin",
				EMPLOYEE_HINT, newUser, "Disabled", "Ninapatel321", "Ninapatel321");
	}

}
