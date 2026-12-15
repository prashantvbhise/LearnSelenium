package common;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class BaseSelenium {

	/**
	 * Test data file, loaded from the classpath (src/main/resources/testdata.txt).
	 * One row per line: username,password,welcomeText
	 */
	public static final String TEST_DATA_FILE = "testdata.txt";

	//@BeforeMethod (groups = {"Sanity", "Regression"})
	public void beforeEveryMethod() {

		// Selenium Manager (Selenium 4.6+) downloads the matching ChromeDriver automatically.
		WebDriverFactory.setDriver(new ChromeDriver());

		WebDriverFactory.getDriver().manage().window().maximize();

		WebDriverFactory.getDriver().get("https://opensource-demo.orangehrmlive.com/");
	}

	//@AfterMethod (groups ={"Sanity", "Regression"})
	public void afterEveryMethod() {

		WebDriverFactory.getDriver().quit();
	}

	@DataProvider(name = "CSVDataProvide")
	public String[][] getDataFromCSVFile() throws IOException {
		List<String[]> rows = new ArrayList<>();

		try (InputStream in = BaseSelenium.class.getClassLoader().getResourceAsStream(TEST_DATA_FILE)) {
			if (in == null) {
				throw new FileNotFoundException(TEST_DATA_FILE + " not found on the classpath (expected in src/main/resources)");
			}
			BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
			String line;
			while ((line = br.readLine()) != null) {
				if (!line.trim().isEmpty()) {
					rows.add(line.trim().split("\\s*,\\s*"));
				}
			}
		}
		return rows.toArray(new String[0][]);
	}

}
