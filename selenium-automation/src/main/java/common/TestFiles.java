package common;

import java.io.FileNotFoundException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;

/**
 * Resolves files kept in src/main/resources/testfiles to an absolute path,
 * which is what a browser file-upload input needs. Works on any machine.
 */
public final class TestFiles {

	private TestFiles() {
	}

	public static String path(String fileName) {
		URL url = TestFiles.class.getClassLoader().getResource("testfiles/" + fileName);
		if (url == null) {
			throw new IllegalStateException(new FileNotFoundException(
					"testfiles/" + fileName + " not found on the classpath (expected in src/main/resources/testfiles)"));
		}
		try {
			return Paths.get(url.toURI()).toAbsolutePath().toString();
		} catch (URISyntaxException e) {
			throw new IllegalStateException(e);
		}
	}
}
