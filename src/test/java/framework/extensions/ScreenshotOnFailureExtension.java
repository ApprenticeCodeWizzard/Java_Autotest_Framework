package framework.extensions;

import framework.config.ConfigurationManager;
import framework.driver.DriverManager;
import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotOnFailureExtension implements AfterTestExecutionCallback {

    private static final Logger LOG = LoggerFactory.getLogger(ScreenshotOnFailureExtension.class);

    private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    @Override
    public void afterTestExecution(ExtensionContext context) {
        if (context.getExecutionException().isEmpty() || !DriverManager.isStarted()) {
            return;
        }
        try {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            Path file = saveToFile(screenshot, context.getRequiredTestMethod().getName());
            Allure.attachment("Screenshot on failure", "image/png", new ByteArrayInputStream(screenshot),
                    AttachmentOptions.withFileExtension(".png"));
            LOG.info("Failure screenshot saved: {}", file);
        } catch (WebDriverException | IOException e) {
            LOG.warn("Could not take failure screenshot: {}", e.getMessage());
        }
    }

    private Path saveToFile(byte[] screenshot, String testMethodName) throws IOException {
        Path folder = Files.createDirectories(ConfigurationManager.getInstance().getScreenshotDir());
        String fileName = testMethodName + "_" + LocalDateTime.now().format(TIMESTAMP) + ".png";
        return Files.write(folder.resolve(fileName), screenshot);
    }
}
