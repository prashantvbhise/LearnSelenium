package common;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Helpers for OrangeHRM 5's "oxd" UI controls, which are custom widgets, not native HTML:
 * dropdowns are divs (so Selenium's Select class does not work), employee names
 * use an autocomplete, and pages show a loading overlay while they fetch data.
 *
 * Field locators in the page objects find the input by its visible label, e.g.
 *   //label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input
 * because the inputs themselves have no id or name.
 */
public final class Oxd {

	private static final By LOADER = By.cssSelector(".oxd-form-loader, .oxd-loading-spinner");
	private static final By LISTBOX_OPTIONS = By.xpath("//div[@role='listbox']//div[@role='option']");

	private Oxd() {
	}

	private static WebDriverWait waiter() {
		return new WebDriverWait(WebDriverFactory.getDriver(), Waits.DEFAULT_TIMEOUT);
	}

	/** Waits until any page/form loading overlay is gone (it blocks clicks while shown). */
	public static void waitForLoaders() {
		waiter().until(ExpectedConditions.invisibilityOfElementLocated(LOADER));
	}

	/** Opens an oxd dropdown and picks the option with exactly this visible text. */
	public static void select(WebElement dropdown, String optionText) {
		waitForLoaders();
		Waits.click(dropdown);
		By option = By.xpath("//div[@role='listbox']//div[@role='option'][normalize-space()='" + optionText + "']");
		waiter().until(ExpectedConditions.elementToBeClickable(option)).click();
	}

	/**
	 * Types a hint into an oxd autocomplete and picks the first real suggestion
	 * (skipping the "Searching...." and "No Records Found" placeholders).
	 *
	 * @return the text of the suggestion that was chosen
	 */
	public static String autocomplete(WebElement input, String hint) {
		waitForLoaders();
		Waits.type(input, hint);
		WebElement choice = waiter().until(d -> {
			List<WebElement> options = d.findElements(LISTBOX_OPTIONS);
			for (WebElement o : options) {
				String t = o.getText().trim();
				if (!t.isEmpty() && !t.startsWith("Searching") && !t.equals("No Records Found")) {
					return o;
				}
			}
			return null;
		});
		String chosen = choice.getText().trim();
		choice.click();
		return chosen;
	}

	/** Clicks a control after any loading overlay has cleared. */
	public static void click(WebElement element) {
		waitForLoaders();
		Waits.click(element);
	}

	/** Types into a field after any loading overlay has cleared. */
	public static void type(WebElement element, String text) {
		waitForLoaders();
		Waits.type(element, text);
	}
}
