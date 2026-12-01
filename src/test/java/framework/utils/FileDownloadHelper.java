package framework.utils;

import framework.config.ConfigurationManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.FluentWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

public final class FileDownloadHelper {

    private static final Logger LOG = LoggerFactory.getLogger(FileDownloadHelper.class);

    private static final Duration POLLING_INTERVAL = Duration.ofMillis(500);
    private static final List<String> TEMPORARY_EXTENSIONS = List.of(".crdownload", ".part", ".tmp");

    private FileDownloadHelper() {
    }

    public static boolean waitForDownload(Path downloadDir, String fileName) {
        Duration timeout = ConfigurationManager.getInstance().getDownloadTimeout();
        String description = "Wait for download of " + fileName + " into " + downloadDir;
        LOG.info(description);
        return Allure.step(description, () -> {
            FluentWait<Path> downloadWait = new FluentWait<>(downloadDir)
                    .withTimeout(timeout)
                    .pollingEvery(POLLING_INTERVAL);
            try {
                downloadWait.until((Path folder) -> isDownloadFinished(folder, fileName));
                LOG.info("File downloaded: {}", fileName);
                return true;
            } catch (TimeoutException e) {
                LOG.warn("File was not downloaded within {}s: {}", timeout.toSeconds(), fileName);
                return false;
            }
        });
    }

    private static boolean isDownloadFinished(Path folder, String fileName) {
        if (!Files.exists(folder.resolve(fileName))) {
            return false;
        }
        File[] files = folder.toFile().listFiles();
        if (files == null) {
            return false;
        }
        for (File file : files) {
            if (isTemporary(file.getName())) {
                return false;
            }
        }
        return true;
    }

    private static boolean isTemporary(String name) {
        for (String extension : TEMPORARY_EXTENSIONS) {
            if (name.endsWith(extension)) {
                return true;
            }
        }
        return false;
    }
}
