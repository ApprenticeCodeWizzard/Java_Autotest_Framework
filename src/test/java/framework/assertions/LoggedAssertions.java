package framework.assertions;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.Assertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LoggedAssertions {

    private static final Logger LOG = LoggerFactory.getLogger(LoggedAssertions.class);

    private LoggedAssertions() {
    }

    public static void assertEquals(Object expected, Object actual, String description) {
        Allure.step("Check: " + description, () -> {
            try {
                Assertions.assertEquals(expected, actual, description);
                LOG.info("CHECK PASSED: {} | value: '{}'", description, actual);
            } catch (AssertionError e) {
                LOG.error("CHECK FAILED: {} | expected: '{}', actual: '{}'", description, expected, actual);
                throw e;
            }
        });
    }

    public static void assertTrue(boolean condition, String description) {
        Allure.step("Check: " + description, () -> {
            try {
                Assertions.assertTrue(condition, description);
                LOG.info("CHECK PASSED: {}", description);
            } catch (AssertionError e) {
                LOG.error("CHECK FAILED: {}", description);
                throw e;
            }
        });
    }
}
