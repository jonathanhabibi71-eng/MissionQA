package AutomationTest.mission.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

    // one driver per thread (good for parallel later)
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    // build Chrome options (incognito + disable password popup)
    private static ChromeOptions buildChromeOptions() {
        ChromeOptions options = new ChromeOptions();

        // ⭐ Incognito
        options.addArguments("--incognito");

        // Basic cleanup
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--no-first-run");
        options.addArguments("--no-default-browser-check");

        // Disable password leak / safety warnings
        options.addArguments(
                "--disable-features=" +
                        "PasswordManagerOnboarding," +
                        "PasswordManagerEnableAccountStorage," +
                        "PasswordLeakDetection," +
                        "SafetyCheck," +
                        "SafeBrowsingEnhancedProtection"
        );
        options.addArguments("--safebrowsing-disable-auto-update");

        // Fresh profile per run (no saved passwords)
        try {
            Path tempProfile = Files.createTempDirectory("selenium-chrome-profile");
            options.addArguments("--user-data-dir=" + tempProfile.toAbsolutePath());
        } catch (Exception e) {
            System.out.println("WARN: Could not create temp profile dir: " + e.getMessage());
        }

        // Disable password manager prefs
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("safebrowsing.password_leak_detection_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        // Hide "Chrome is being controlled by automated test software"
        options.setExperimentalOption("excludeSwitches",
                Arrays.asList("enable-automation"));

        return options;
    }

    // start browser
    public static void initDriver() {
        if (driver.get() == null) {
            WebDriverManager.chromedriver().setup();

            // ✅ USE OPTIONS HERE
            ChromeOptions options = buildChromeOptions();
            WebDriver d = new ChromeDriver(options);

            d.manage().window().maximize();
            driver.set(d);
        }
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        WebDriver d = driver.get();
        if (d != null) {
            d.quit();
            driver.remove();
        }
    }
}