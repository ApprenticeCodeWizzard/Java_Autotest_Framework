package framework.config;

import java.util.Arrays;
import java.util.Locale;

public enum Browser {
    CHROME,
    FIREFOX;

    public static Browser fromName(String name) {
        String normalized = name.trim().toUpperCase(Locale.ROOT);
        for (Browser browser : values()) {
            if (browser.name().equals(normalized)) {
                return browser;
            }
        }
        throw new IllegalArgumentException("Unsupported browser '" + name + "'. Supported: "
                + Arrays.toString(values()).toLowerCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return name().toLowerCase(Locale.ROOT);
    }
}
