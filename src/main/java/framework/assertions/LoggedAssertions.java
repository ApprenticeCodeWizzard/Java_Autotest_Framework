package framework.assertions;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.Assertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LoggedAssertions {

    private static final Logger LOG = LoggerFactory.getLogger(LoggedAssertions.class);

    private LoggedAssertions() {
    }

    public static void checkEquals(Object expected, Object actual, String description) {
        LOG.info("Check: {} | expected: '{}', actual: '{}'", description, expected, actual);
        Allure.step("Check: " + description, () -> Assertions.assertEquals(expected, actual, description));
    }

    public static void checkTrue(boolean condition, String description) {
        LOG.info("Check: {} | actual: {}", description, condition);
        Allure.step("Check: " + description, () -> Assertions.assertTrue(condition, description));
    }
}
