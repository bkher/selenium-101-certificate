package driver;

import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.yaml.snakeyaml.Yaml;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void initDriver(String browser) {

        if (driver.get() != null) {
            return;
        }

        try {
            // 🔹 Load LambdaTest credentials from YAML
            Yaml yaml = new Yaml();
            InputStream is = DriverFactory.class
                    .getClassLoader()
                    .getResourceAsStream("lambdatest.yml");

            Map<String, Object> data = yaml.load(is);
            Map<String, String> lt = (Map<String, String>) data.get("lambdatest");

            String username = lt.get("username");
            String accessKey = lt.get("accessKey");

            // LambdaTest Options (Automation Capabilities Generator)
            HashMap<String, Object> ltOptions = new HashMap<>();
            ltOptions.put("username", username);
            ltOptions.put("accessKey", accessKey);

            // REQUIRED logs
            ltOptions.put("network", true);
            ltOptions.put("video", true);
            ltOptions.put("console", true);
            ltOptions.put("visual", true);

            // Meta
            ltOptions.put("project", "Selenium 101 Certification");
            ltOptions.put("build", "Selenium101-Build");
            ltOptions.put("name", "Parallel Test - " + browser);
            ltOptions.put("selenium_version", "4.0.0");
            ltOptions.put("w3c", true);

            WebDriver wd;

            // Browser-specific options
            switch (browser.toLowerCase()) {

                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    firefoxOptions.setPlatformName("Windows 10");
                    firefoxOptions.setBrowserVersion("latest");
                    firefoxOptions.setCapability("LT:Options", ltOptions);

                    wd = new RemoteWebDriver(
                            new URL("https://hub.lambdatest.com/wd/hub"),
                            firefoxOptions
                    );
                    break;

                case "chrome":
                default:
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.setPlatformName("Windows 10");
                    chromeOptions.setBrowserVersion("latest");
                    chromeOptions.setCapability("LT:Options", ltOptions);

                    wd = new RemoteWebDriver(
                            new URL("https://hub.lambdatest.com/wd/hub"),
                            chromeOptions
                    );
                    break;
            }

            driver.set(wd);

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize LambdaTest driver", e);
        }
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
