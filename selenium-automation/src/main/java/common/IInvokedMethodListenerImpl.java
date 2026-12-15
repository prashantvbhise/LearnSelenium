package common;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestContext;
import org.testng.ITestResult;

public class IInvokedMethodListenerImpl implements IInvokedMethodListener {

	public static final String LOGIN_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

	public void afterInvocation(IInvokedMethod method, ITestResult testResult, ITestContext context) {
		System.out.println("***********afterInvocation***********");

		WebDriverFactory.getDriver().quit();
	}

	public void beforeInvocation(IInvokedMethod method, ITestResult testResult, ITestContext context) {
		System.out.println("***********beforeInvocation***********");

		// Selenium Manager (Selenium 4.6+) downloads the matching ChromeDriver automatically.
		WebDriverFactory.setDriver(new ChromeDriver());

		WebDriverFactory.getDriver().manage().window().maximize();

		WebDriverFactory.getDriver().get(LOGIN_URL);

		// Wait for the login form instead of a fixed 6-second sleep.
		Waits.visible(By.name("username"));
	}

}
