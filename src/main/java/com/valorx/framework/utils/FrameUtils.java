package com.valorx.framework.utils;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

/**
 * Helpers for switching into the Wave iframe and back to default content.
 *
 * <p>{@link #switchToWaveFrame()} is the only method tests/pages need.
 * It is safe to call at any point — whether the driver is currently at the
 * top-level document or already inside the Wave frame — and it tries every
 * known iframe selector automatically, so no single hard-coded selector
 * needs to be maintained.
 */
@Slf4j
public final class FrameUtils {

    /**
     * All known CSS selectors that may match the Wave iframe, tried in order.
     * Add new selectors here if the DOM changes; no other code needs to change.
     */
    private static final List<String> WAVE_FRAME_SELECTORS = List.of(
        "iframe.THIS.full-screen",
        "iframe.full-screen",
        ".valorxwaveGridWizardComponent iframe",
        "valorxwave-embedded iframe",
        "iframe[name*='wave']",
        "iframe[src*='wave']"
    );

    private FrameUtils() {}

    // ── Public API ───────────────────────────────────────────────────────────

    /**
     * Attempts to switch into the Wave iframe.
     *
     * <p>Always resets to default content first, then tries every known
     * Wave iframe selector in order.  If no iframe is found within the
     * timeout, logs a warning and returns {@code false} — the driver
     * context remains at default content and page objects that target
     * native LWC / Shadow-DOM elements will still work.
     *
     * @return {@code true} if an iframe was found and entered,
     *         {@code false} if no iframe matched (non-fatal)
     */
    public static boolean switchToWaveFrame() {
        WebDriver driver = WebDriverRunner.getWebDriver();
        driver.switchTo().defaultContent();
        try {
            WebElement frame = findFrameWithRetry(driver, Duration.ofSeconds(30));
            driver.switchTo().frame(frame);
            log.debug("Switched into Wave iframe");
            return true;
        } catch (IllegalStateException e) {
            log.warn("Wave iframe not found — continuing without iframe switch. " +
                     "Wave elements will be accessed as native LWC components. ({})", e.getMessage());
            return false;
        }
    }

    /**
     * Returns focus to the top-level document (exits all nested frames).
     */
    public static void switchToDefaultContent() {
        log.debug("Switching back to default content");
        WebDriverRunner.getWebDriver().switchTo().defaultContent();
    }

    /**
     * Exits only one level of frame nesting (parent frame).
     */
    public static void switchToParentFrame() {
        log.debug("Switching to parent frame");
        WebDriverRunner.getWebDriver().switchTo().parentFrame();
    }

    /**
     * Switches into a specific iframe by CSS selector.
     */
    public static void switchToFrame(String cssSelectorForFrame) {
        log.debug("Switching to frame: {}", cssSelectorForFrame);
        WebDriver driver = WebDriverRunner.getWebDriver();
        WebElement frame = findFrame(driver, cssSelectorForFrame, Duration.ofSeconds(15));
        driver.switchTo().frame(frame);
    }

    /**
     * Switches into an iframe represented by a {@link SelenideElement}.
     */
    public static void switchToFrame(SelenideElement frameElement) {
        log.debug("Switching to frame via SelenideElement: {}", frameElement.getSearchCriteria());
        WebDriverRunner.getWebDriver().switchTo().frame(frameElement.toWebElement());
    }

    /**
     * Switches into a specific iframe by index (0-based).
     */
    public static void switchToFrame(int index) {
        log.debug("Switching to frame index: {}", index);
        WebDriverRunner.getWebDriver().switchTo().frame(index);
    }

    /**
     * Resets to default content then re-enters the Wave iframe.
     * Alias kept for backward compatibility.
     * @return {@code true} if an iframe was found and entered
     */
    public static boolean resetToWaveFrame() {
        return switchToWaveFrame();
    }

    // ── Private helpers ──────────────────────────────────────────────────────

    /**
     * Polls all known Wave frame selectors until one matches or timeout expires.
     */
    private static WebElement findFrameWithRetry(WebDriver driver, Duration timeout) {
        long deadline = System.currentTimeMillis() + timeout.toMillis();
        String lastError = "";
        while (System.currentTimeMillis() < deadline) {
            for (String selector : WAVE_FRAME_SELECTORS) {
                try {
                    WebElement el = driver.findElement(By.cssSelector(selector));
                    if (el.isDisplayed()) {
                        log.debug("Wave iframe found via selector: {}", selector);
                        return el;
                    }
                } catch (Exception ignored) {
                    lastError = selector;
                }
            }
            WaitUtils.sleep(Duration.ofMillis(500));
        }
        throw new IllegalStateException(
            "Wave iframe not found within " + timeout.getSeconds() + "s. " +
            "Tried selectors: " + WAVE_FRAME_SELECTORS + ". Last miss: " + lastError);
    }

    private static WebElement findFrame(WebDriver driver, String cssSelector, Duration timeout) {
        long deadline = System.currentTimeMillis() + timeout.toMillis();
        while (System.currentTimeMillis() < deadline) {
            try {
                WebElement el = driver.findElement(By.cssSelector(cssSelector));
                if (el.isDisplayed()) return el;
            } catch (Exception ignored) {}
            WaitUtils.sleep(Duration.ofMillis(500));
        }
        throw new IllegalStateException(
            "Frame '" + cssSelector + "' did not appear within " + timeout.getSeconds() + "s.");
    }
}
