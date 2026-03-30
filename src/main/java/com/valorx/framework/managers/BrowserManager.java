package com.valorx.framework.managers;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import com.valorx.framework.config.ConfigManager;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Responsible for constructing a {@link WebDriver} instance.
 *
 * <p>Two modes are supported, selected by {@code connectToExistingBrowser} in
 * {@code common.properties}:
 * <ol>
 *   <li><b>New session</b> – Selenide launches a fresh Chrome window.</li>
 *   <li><b>Existing session</b> – attaches to a Chrome that was started with
 *       {@code --remote-debugging-port=<port>} and is accessible at
 *       {@code debuggerAddress}.</li>
 * </ol>
 */
@Slf4j
public final class BrowserManager {

    private BrowserManager() {}

    /**
     * Creates (or attaches to) a WebDriver and registers it with
     * {@link WebDriverRunner} so Selenide can use it.
     *
     * @return the active {@link WebDriver} instance
     */
    public static WebDriver initDriver() {
        ConfigManager cfg = ConfigManager.get();

        if (cfg.isConnectToExistingBrowser()) {
            return attachToExistingBrowser(cfg.getDebuggerAddress());
        } else {
            return launchNewBrowser(cfg);
        }
    }

    // ── Private helpers ──────────────────────────────────────────────────────

    /**
     * Attaches to an already-running Chrome session via Remote Debugging
     * Protocol. The caller must have started Chrome with
     * {@code --remote-debugging-port=<port>}.
     */
    private static WebDriver attachToExistingBrowser(String debuggerAddress) {
        log.info("Attaching to existing Chrome session at {}", debuggerAddress);

        // Suppress noisy Selenium/ChromeDriver console output
        System.setProperty("webdriver.chrome.silentOutput", "true");
        Logger.getLogger("org.openqa.selenium").setLevel(Level.OFF);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("debuggerAddress", debuggerAddress);
        // Allow the driver to reach extension targets
        options.setExperimentalOption("enableExtensionTargets", true);
        // Use the JDK HTTP client to avoid WinHTTP issues on Windows
        System.setProperty("webdriver.http.factory", "jdk-http-client");

        WebDriver driver = new ChromeDriver(options);
        WebDriverRunner.setWebDriver(driver);

        log.info("Successfully attached to existing Chrome session");
        return driver;
    }

    /**
     * Launches a brand-new Chrome window configured for automation.
     */
    private static WebDriver launchNewBrowser(ConfigManager cfg) {
        log.info("Launching new {} browser", cfg.getBrowser());

        Configuration.browser = cfg.getBrowser();
        Configuration.timeout = Duration.ofSeconds(cfg.getTimeout()).toMillis();
        Configuration.headless = false;

        ChromeOptions options = buildDefaultChromeOptions();
        Configuration.browserCapabilities = Configuration.browserCapabilities.merge(options);

        // Trigger Selenide browser creation and maximize window
        WebDriver driver = WebDriverRunner.getAndCheckWebDriver();
        driver.manage().window().maximize();

        log.info("Browser launched successfully");
        return driver;
    }

    private static ChromeOptions buildDefaultChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions-except");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        return options;
    }
}
