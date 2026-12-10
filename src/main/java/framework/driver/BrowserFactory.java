package framework.driver;

import framework.config.Browser;
import framework.config.ConfigurationManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public final class BrowserFactory {

    private static final Logger LOG = LoggerFactory.getLogger(BrowserFactory.class);

    private static final String DOWNLOADABLE_MIME_TYPES = "application/pdf,application/x-pdf,application/octet-stream";

    private BrowserFactory() {
    }

    public static WebDriver create(Path downloadDir) {
        ConfigurationManager config = ConfigurationManager.getInstance();
        Browser browser = config.getBrowser();
        LOG.info("Starting {} (headless={}), download folder: {}", browser, config.isHeadless(), downloadDir);

        WebDriver driver = switch (browser) {
            case CHROME -> new ChromeDriver(chromeOptions(config, downloadDir));
            case FIREFOX -> new FirefoxDriver(firefoxOptions(config, downloadDir));
        };

        driver.manage().window().setSize(new Dimension(config.getWindowWidth(), config.getWindowHeight()));
        driver.manage().timeouts().pageLoadTimeout(config.getPageLoadTimeout());
        return driver;
    }

    private static ChromeOptions chromeOptions(ConfigurationManager config, Path downloadDir) {
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadDir.toString());
        prefs.put("download.prompt_for_download", false);
        prefs.put("download.directory_upgrade", true);
        prefs.put("plugins.always_open_pdf_externally", true);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--window-size=" + config.getWindowWidth() + "," + config.getWindowHeight());
        if (config.isHeadless()) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static FirefoxOptions firefoxOptions(ConfigurationManager config, Path downloadDir) {
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("browser.download.folderList", 2);
        options.addPreference("browser.download.dir", downloadDir.toString());
        options.addPreference("browser.download.useDownloadDir", true);
        options.addPreference("browser.download.manager.showWhenStarting", false);
        options.addPreference("browser.download.always_ask_before_handling_new_types", false);
        options.addPreference("browser.helperApps.neverAsk.saveToDisk", DOWNLOADABLE_MIME_TYPES);
        options.addPreference("pdfjs.disabled", true);
        options.addArguments("--width=" + config.getWindowWidth(), "--height=" + config.getWindowHeight());
        if (config.isHeadless()) {
            options.addArguments("-headless");
        }
        return options;
    }
}
