package com.valorx.framework.managers;

import com.codeborne.selenide.Selenide;
import com.valorx.framework.config.ConfigManager;
import com.valorx.framework.config.ExecutionMode;
import com.valorx.framework.utils.FrameUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * Handles top-level application navigation.
 *
 * <p>The behaviour is determined by {@code executionMode} in
 * {@code common.properties}:
 * <ul>
 *   <li><b>EMBEDDED</b> – opens {@code baseUrl}, waits for the page to load,
 *       then delegates iframe switching to {@link FrameUtils}.</li>
 *   <li><b>EXTENSION</b> – assumes the Wave Extension is already loaded in the
 *       existing Chrome session; navigates to the extension's own URL when
 *       {@code baseUrl} is set.</li>
 * </ul>
 */
@Slf4j
public final class NavigationManager {

    private NavigationManager() {}

    /**
     * Opens the application entry point according to the configured
     * {@link ExecutionMode}.
     *
     * <p>When {@code connectToExistingBrowser=true} the browser is already on
     * the target page, so no URL navigation is performed.
     */
    public static void openApplication() {
        ConfigManager cfg = ConfigManager.get();

        if (cfg.isConnectToExistingBrowser()) {
            log.info("connectToExistingBrowser=true – skipping URL navigation, using current tab");
            return;
        }

        ExecutionMode mode = cfg.getExecutionMode();
        log.info("Opening application in {} mode", mode);

        switch (mode) {
            case EMBEDDED  -> openEmbedded(cfg);
            case EXTENSION -> openExtension(cfg);
        }
    }

    /**
     * Navigates to a specific relative path inside the application.
     * Useful for bookmarking a Wave Dashboard or record page.
     *
     * @param relativePath e.g. {@code "/lightning/n/YourAppPage"}
     */
    public static void navigateTo(String relativePath) {
        ConfigManager cfg = ConfigManager.get();
        String url = cfg.getBaseUrl().replaceAll("/$", "") + relativePath;
        log.info("Navigating to {}", url);
        Selenide.open(url);
    }

    // ── Private helpers ──────────────────────────────────────────────────────

    private static void openEmbedded(ConfigManager cfg) {
        String url = cfg.getBaseUrl();
        if (url == null || url.isBlank()) {
            throw new IllegalStateException(
                "baseUrl must be set in common.properties when executionMode=embedded");
        }
        log.info("Opening embedded URL: {}", url);
        Selenide.open(url);
        // The Wave component loads inside an iframe; switch into it once the
        // page is ready.  Callers can also call FrameUtils.switchToWaveFrame()
        // lazily when they actually need to interact with Wave content.
        log.info("Embedded page opened. Call FrameUtils.switchToWaveFrame() before interacting with Wave.");
    }

    private static void openExtension(ConfigManager cfg) {
        String url = cfg.getBaseUrl();
        if (url != null && !url.isBlank()) {
            log.info("Opening extension URL: {}", url);
            Selenide.open(url);
        } else {
            log.info("Extension mode: no URL navigation – using the existing Chrome tab");
        }
    }
}
