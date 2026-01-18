package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class BrowserHandler {

    private static WebDriver driver;
    private static final Properties properties = loadProperties();

    private BrowserHandler() {

    }

    public static WebDriver getDriver() {
        if (driver == null) {
            driver = createDriver();
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
    public static String getBaseUrl() {
        return properties.getProperty("baseUrl");
    }
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    private static WebDriver createDriver() {

        var browser = properties
                .getProperty("browserName", "chrome")
                .toLowerCase();

        return switch (browser) {

            case "chrome" -> {
                var options = new ChromeOptions();
                options.addArguments("--incognito");
                yield new ChromeDriver(options);
            }

            case "edge" -> new EdgeDriver();

            default -> throw new IllegalArgumentException(
                    "Unsupported browser: " + browser
            );
        };
    }

    private static Properties loadProperties() {

        var props = new Properties();

        try (InputStream is =
                     BrowserHandler.class
                             .getClassLoader()
                             .getResourceAsStream("config.properties")) {

            if (is == null) {
                throw new RuntimeException("config.properties not found");
            }

            props.load(is);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load config properties", e);
        }

        return props;
    }
}
