package common;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Explicit-wait helpers. Use these instead of Thread.sleep: they return as soon as
 * the condition is met and fail with a clear TimeoutException if it never is.
 * Works with PageFactory (@FindBy) proxies and with By locators.
 */
public final class Waits {

	/** Default timeout. Override with -Dwait.timeout.seconds=NN */
	public static final Duration DEFAULT_TIMEOUT =
			Duration.ofSeconds(Long.getLong("wait.timeout.seconds", 15));

	private Waits() {
	}

	private static WebDriverWait waiter() {
		return new WebDriverWait(WebDriverFactory.getDriver(), DEFAULT_TIMEOUT);
	}

	public static WebElement visible(WebElement element) {
		return waiter().until(ExpectedConditions.visibilityOf(element));
	}

	public static WebElement visible(By locator) {
		return waiter().until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public static WebElement clickable(WebElement element) {
		return waiter().until(ExpectedConditions.elementToBeClickable(element));
	}

	/** Waits until the element is clickable, then clicks it. */
	public static void click(WebElement element) {
		clickable(element).click();
	}

	/** Waits until the element is visible, clears it, then types the text. */
	public static void type(WebElement element, String text) {
		WebElement el = visible(element);
		el.clear();
		el.sendKeys(text);
	}

	/** Waits until the element is visible and has non-empty text, then returns that text. */
	public static String text(WebElement element) {
		visible(element);
		waiter().until(d -> !element.getText().trim().isEmpty());
		return element.getText();
	}

	public static void urlContains(String fragment) {
		waiter().until(ExpectedConditions.urlContains(fragment));
	}

	public static void urlMatches(String regex) {
		waiter().until(ExpectedConditions.urlMatches(regex));
	}

	public static void invisible(WebElement element) {
		waiter().until(ExpectedConditions.invisibilityOf(element));
	}
}
