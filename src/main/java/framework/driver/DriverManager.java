package framework.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

public final class DriverManager {

    private static final Logger LOG = LoggerFactory.getLogger(DriverManager.class);

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver start(Path downloadDir) {
        WebDriver driver = BrowserFactory.create(downloadDir);
        DRIVER.set(driver);
        return driver;
    }

    public static boolean isStarted() {
        return DRIVER.get() != null;
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not started for this thread");
        }
        return driver;
    }

    public static void quit() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            return;
        }
        try {
            driver.quit();
            LOG.info("Browser closed");
        } catch (WebDriverException e) {
            LOG.warn("Browser did not close cleanly: {}", e.getMessage());
        } finally {
            DRIVER.remove();
        }
    }
}
