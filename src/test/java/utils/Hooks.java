package utils;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import org.assertj.core.api.SoftAssertions;

import java.io.IOException;


public class Hooks {

    private static SoftAssertions softAssertions;

    public static SoftAssertions getSoftAssertions() {
        if (softAssertions == null) {
            softAssertions = new SoftAssertions();
        }
        return softAssertions;
    }

    @AfterAll
    public static void cleanupTempxyzFiles() throws IOException {
        boolean cleanupEnabled = Boolean.parseBoolean(ConfigManager.getProperty("cleanupTempTestDataFiles"));

        if (cleanupEnabled) {
            for (String filePath : xyzDataProcessor.getGeneratedTempFiles()) {
                FileOperations.deleteFile(filePath);
            }
        }
    }

    @Before(order = 1)
    public void setupSoftAssertions() {
        softAssertions = new SoftAssertions();
    }

    @After(order = 1)
    public void assertAll() {
        if (softAssertions != null) {
            softAssertions.assertAll();  // This will report all assertion failures at once
        }
    }
}
