package framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Properties;

public final class ConfigurationManager {

    private static final String CONFIG_FILE = "config.properties";

    private static ConfigurationManager instance;

    private final Properties properties;

    private ConfigurationManager() {
        properties = loadProperties();
        validateConfigValues();
    }

    public static synchronized ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }

    public Browser getBrowser() {
        return Browser.fromName(getString("browser"));
    }

    public boolean isHeadless() {
        return getBoolean("headless");
    }

    public int getWindowWidth() {
        return getPositiveInt("window.width");
    }

    public int getWindowHeight() {
        return getPositiveInt("window.height");
    }

    public String getEpamUrl() {
        return getString("epam.url");
    }

    public String getHerokuappUrl() {
        return getString("herokuapp.url");
    }

    public Duration getExplicitTimeout() {
        return getSeconds("timeout.explicit.seconds");
    }

    public Duration getPageLoadTimeout() {
        return getSeconds("timeout.page.load.seconds");
    }

    public Duration getCookieBannerTimeout() {
        return getSeconds("timeout.cookie.banner.seconds");
    }

    public Duration getDownloadTimeout() {
        return getSeconds("timeout.download.seconds");
    }

    public Path getDownloadDir() {
        return getPath("download.dir");
    }

    public Path getScreenshotDir() {
        return getPath("screenshot.dir");
    }

    @Override
    public String toString() {
        return "browser=" + getBrowser()
                + ", headless=" + isHeadless()
                + ", window=" + getWindowWidth() + "x" + getWindowHeight()
                + ", explicitTimeout=" + getExplicitTimeout().toSeconds() + "s";
    }

    private void validateConfigValues() {
        getBrowser();
        isHeadless();
        getWindowWidth();
        getWindowHeight();
        getEpamUrl();
        getHerokuappUrl();
        getExplicitTimeout();
        getPageLoadTimeout();
        getCookieBannerTimeout();
        getDownloadTimeout();
        getDownloadDir();
        getScreenshotDir();
    }

    private Properties loadProperties() {
        InputStream stream = ConfigurationManager.class.getClassLoader().getResourceAsStream(CONFIG_FILE);
        if (stream == null) {
            throw new IllegalStateException("Configuration file not found on classpath: " + CONFIG_FILE);
        }
        Properties loaded = new Properties();
        try (Reader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
            loaded.load(reader);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read configuration file: " + CONFIG_FILE, e);
        }
        return loaded;
    }

    private String getString(String key) {
        String fromCommandLine = System.getProperty(key);
        if (fromCommandLine != null && !fromCommandLine.isBlank()) {
            return fromCommandLine.trim();
        }
        String fromFile = properties.getProperty(key);
        if (fromFile == null || fromFile.isBlank()) {
            throw new IllegalStateException("Missing configuration value '" + key + "' in " + CONFIG_FILE);
        }
        return fromFile.trim();
    }

    private boolean getBoolean(String key) {
        String value = getString(key);
        if (value.equalsIgnoreCase("true")) {
            return true;
        }
        if (value.equalsIgnoreCase("false")) {
            return false;
        }
        throw new IllegalStateException("Configuration value '" + key + "' must be true or false, but was: " + value);
    }

    private int getPositiveInt(String key) {
        String value = getString(key);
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

    private Duration getSeconds(String key) {
        return Duration.ofSeconds(getPositiveInt(key));
    }

    private Path getPath(String key) {
        return Path.of(getString(key)).toAbsolutePath();
    }
}
