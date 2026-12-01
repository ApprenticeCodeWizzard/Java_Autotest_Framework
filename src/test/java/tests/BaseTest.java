package tests;

import framework.config.ConfigurationManager;
import framework.driver.DriverManager;
import framework.extensions.ScreenshotOnFailureExtension;
import framework.extensions.TestLoggingExtension;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@ExtendWith({TestLoggingExtension.class, ScreenshotOnFailureExtension.class})
public abstract class BaseTest {

    private static final Logger LOG = LoggerFactory.getLogger(BaseTest.class);

    protected WebDriver driver;
    protected Path downloadDir;

    @BeforeEach
    void setUp() throws IOException {
        ConfigurationManager config = ConfigurationManager.getInstance();
        LOG.info("Configuration: {}", config);
        Allure.parameter("Browser", config.getBrowser().toString());

        downloadDir = Files.createDirectories(config.getDownloadDir().resolve(UUID.randomUUID().toString()));
        driver = DriverManager.start(downloadDir);
    }

    @AfterEach
    void tearDown() {
        DriverManager.quit();
    }
}
