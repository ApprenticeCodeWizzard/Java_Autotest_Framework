package framework.config;

import java.nio.file.Path;
import java.time.Duration;
import java.util.ResourceBundle;

public final class ConfigurationManager {

    private static final String CONFIG_NAME = "config";

    private static ConfigurationManager instance;

    private final ResourceBundle bundle;

    private final Browser browser;
    private final boolean headless;
    private final int windowWidth;
    private final int windowHeight;
    private final String epamUrl;
    private final String herokuappUrl;
    private final Duration explicitTimeout;
    private final Duration pageLoadTimeout;
    private final Duration cookieBannerTimeout;
    private final Duration downloadTimeout;
    private final Path downloadDir;
    private final Path screenshotDir;

    private ConfigurationManager() {
        bundle = ResourceBundle.getBundle(CONFIG_NAME);

        browser = Browser.fromName(readString("browser"));
        headless = readBoolean("headless");
        windowWidth = readPositiveInt("window.width");
        windowHeight = readPositiveInt("window.height");
        epamUrl = readString("epam.url");
        herokuappUrl = readString("herokuapp.url");
        explicitTimeout = readSeconds("timeout.explicit.seconds");
        pageLoadTimeout = readSeconds("timeout.page.load.seconds");
        cookieBannerTimeout = readSeconds("timeout.cookie.banner.seconds");
        downloadTimeout = readSeconds("timeout.download.seconds");
        downloadDir = readPath("download.dir");
        screenshotDir = readPath("screenshot.dir");
    }

    public static ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }

    public Browser getBrowser() {
        return browser;
    }

    public boolean isHeadless() {
        return headless;
    }

    public int getWindowWidth() {
        return windowWidth;
    }

    public int getWindowHeight() {
        return windowHeight;
    }

    public String getEpamUrl() {
        return epamUrl;
    }

    public String getHerokuappUrl() {
        return herokuappUrl;
    }

    public Duration getExplicitTimeout() {
        return explicitTimeout;
    }

    public Duration getPageLoadTimeout() {
        return pageLoadTimeout;
    }

    public Duration getCookieBannerTimeout() {
        return cookieBannerTimeout;
    }

    public Duration getDownloadTimeout() {
        return downloadTimeout;
    }

    public Path getDownloadDir() {
        return downloadDir;
    }

    public Path getScreenshotDir() {
        return screenshotDir;
    }

    @Override
    public String toString() {
        return "browser=" + browser
                + ", headless=" + headless
                + ", window=" + windowWidth + "x" + windowHeight
                + ", explicitTimeout=" + explicitTimeout.toSeconds() + "s";
    }

    private String readString(String key) {
        String fromCommandLine = System.getProperty(key);
        if (fromCommandLine != null && !fromCommandLine.isBlank()) {
            return fromCommandLine.trim();
        }
        if (!bundle.containsKey(key) || bundle.getString(key).isBlank()) {
            throw new IllegalStateException("Missing configuration value '" + key + "' in " + CONFIG_NAME + ".properties");
        }
        return bundle.getString(key).trim();
    }

    private boolean readBoolean(String key) {
        String value = readString(key);
        if (value.equalsIgnoreCase("true")) {
            return true;
        }
        if (value.equalsIgnoreCase("false")) {
            return false;
        }
        throw new IllegalStateException("Configuration value '" + key + "' must be true or false, but was: " + value);
    }

    private int readPositiveInt(String key) {
        String value = readString(key);
        int number;
        try {
            number = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalStateException("Configuration value '" + key + "' must be a number, but was: " + value, e);
        }
        if (number <= 0) {
            throw new IllegalStateException("Configuration value '" + key + "' must be positive, but was: " + value);
        }
        return number;
    }

    private Duration readSeconds(String key) {
        return Duration.ofSeconds(readPositiveInt(key));
    }

    private Path readPath(String key) {
        return Path.of(readString(key)).toAbsolutePath();
    }
}
