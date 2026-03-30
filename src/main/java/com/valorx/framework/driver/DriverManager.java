package com.valorx.framework.driver;

import com.codeborne.selenide.WebDriverRunner;
import com.valorx.framework.config.ConfigManager;
import com.valorx.framework.managers.BrowserManager;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;

/**
 * Thread-safe holder for the active {@link WebDriver}.
 *
 * <p>Delegates browser creation to {@link BrowserManager} and tracks whether
 * the session was opened by the framework itself (vs. attaching to an
 * existing one), so {@link #quit()} can decide whether to close it.
 */
@Slf4j
public final class DriverManager {

    // Per-thread storage so parallel test classes don't share state
    private static final ThreadLocal<WebDriver> driverHolder = new ThreadLocal<>();
    private static final ThreadLocal<Boolean>   ownedByUs    = new ThreadLocal<>();

    private DriverManager() {}

    /**
     * Initialises the driver for the current thread (idempotent – safe to call
     * multiple times; creates a new session only when none is active).
     */
    public static void init() {
        if (driverHolder.get() != null) {
            log.debug("Driver already initialised for thread '{}'",
                      Thread.currentThread().getName());
            return;
        }

        ConfigManager cfg = ConfigManager.get();
        boolean connectToExisting = cfg.isConnectToExistingBrowser();

        log.info("Initialising driver (connectToExisting={})", connectToExisting);
        WebDriver driver = BrowserManager.initDriver();

        driverHolder.set(driver);
        ownedByUs.set(!connectToExisting); // we own it only when we launched it
    }

    /**
     * Returns the WebDriver for the current thread.
     *
     * @throws IllegalStateException if {@link #init()} has not been called yet
     */
    public static WebDriver getDriver() {
        WebDriver driver = driverHolder.get();
        if (driver == null) {
            throw new IllegalStateException(
                "WebDriver is not initialised. Call DriverManager.init() first.");
        }
        return driver;
    }

    /**
     * Closes the browser and cleans up thread-local state.
     * The browser is only quit when the framework opened it; when the test
     * attached to an existing session the window is intentionally left open.
     */
    public static void quit() {
        Boolean owned = ownedByUs.get();
        if (Boolean.TRUE.equals(owned)) {
            if (WebDriverRunner.hasWebDriverStarted()) {
                log.info("Quitting browser for thread '{}'",
                         Thread.currentThread().getName());
                WebDriverRunner.closeWebDriver();
            }
        } else {
            log.info("Skipping browser quit – session was pre-existing");
        }
        driverHolder.remove();
        ownedByUs.remove();
    }

    /** {@code true} when the framework launched this browser session. */
    public static boolean isOwnedByFramework() {
        return Boolean.TRUE.equals(ownedByUs.get());
    }
}
