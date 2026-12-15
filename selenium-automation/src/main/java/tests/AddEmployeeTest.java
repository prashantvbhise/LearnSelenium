package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import common.IInvokedMethodListenerImpl;
import common.TestFiles;
import pages.LoginPage;

@Listeners(IInvokedMethodListenerImpl.class)
public class AddEmployeeTest  {

	/** Usernames must be unique on the demo site, so each run adds a suffix. */
	private static String unique(String base) {
		return base + System.currentTimeMillis() % 1_000_000;
	}

	@Test (groups = {"Sanity", "Regression"})
	public void addEmployeeWithLogin() {

		LoginPage lp= new LoginPage();
		lp.successfulLogin("Admin", "admin123")
			.clickPimLinks()
				.clickonAddEmployeeButton()
					.verifyAddingEmployee("Rajesh", "Damodar", "Singh",
							TestFiles.path("photo.png"),
							unique("Rajesh"), "Rajesh123", "Rajesh123", "Enabled");
	}

	@Test (groups = {"Sanity"})
	public void addEmployeeWithoutLogin() {

		LoginPage lp= new LoginPage();
		lp.successfulLogin("Admin", "admin123")
			.clickPimLinks()
				.clickonAddEmployeeButton()
					.verifyAddingEmployeeWithoutLogin("Rajesh", "Damodar", "Singh",
							TestFiles.path("photo.png"));
	}

}
