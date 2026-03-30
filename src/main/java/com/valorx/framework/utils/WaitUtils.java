package com.valorx.framework.utils;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.config.ConfigManager;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;

/**
 * Explicit-wait utilities built on top of Selenide conditions.
 *
 * <p>The default timeout is sourced from {@link ConfigManager#getTimeout()}.
 * Individual methods accept an explicit timeout for cases that need a
 * different threshold.
 */
@Slf4j
public final class WaitUtils {

    private WaitUtils() {}

    private static Duration defaultTimeout() {
        return Duration.ofSeconds(ConfigManager.get().getTimeout());
    }

    // ── Visibility ───────────────────────────────────────────────────────────

    public static SelenideElement waitForVisible(SelenideElement element) {
        return waitForVisible(element, defaultTimeout());
    }

    public static SelenideElement waitForVisible(SelenideElement element, Duration timeout) {
        log.debug("Waiting up to {}s for element to be visible", timeout.getSeconds());
        return element.shouldBe(Condition.visible, timeout);
    }

    public static SelenideElement waitForHidden(SelenideElement element) {
        return waitForHidden(element, defaultTimeout());
    }

    public static SelenideElement waitForHidden(SelenideElement element, Duration timeout) {
        log.debug("Waiting up to {}s for element to be hidden", timeout.getSeconds());
        return element.shouldBe(Condition.hidden, timeout);
    }

    // ── Enabled ──────────────────────────────────────────────────────────────

    public static SelenideElement waitForEnabled(SelenideElement element) {
        return waitForEnabled(element, defaultTimeout());
    }

    public static SelenideElement waitForEnabled(SelenideElement element, Duration timeout) {
        log.debug("Waiting up to {}s for element to be enabled", timeout.getSeconds());
        return element.shouldBe(Condition.enabled, timeout);
    }

    // ── Text ─────────────────────────────────────────────────────────────────

    public static SelenideElement waitForText(SelenideElement element, String expectedText) {
        return waitForText(element, expectedText, defaultTimeout());
    }

    public static SelenideElement waitForText(SelenideElement element,
                                               String expectedText,
                                               Duration timeout) {
        log.debug("Waiting up to {}s for text '{}'", timeout.getSeconds(), expectedText);
        return element.shouldHave(Condition.text(expectedText), timeout);
    }

    // ── Existence ────────────────────────────────────────────────────────────

    public static SelenideElement waitForExist(By locator) {
        return waitForExist(locator, defaultTimeout());
    }

    public static SelenideElement waitForExist(By locator, Duration timeout) {
        log.debug("Waiting up to {}s for locator {} to exist", timeout.getSeconds(), locator);
        return $(locator).shouldBe(Condition.exist, timeout);
    }

    // ── Pause ────────────────────────────────────────────────────────────────

    /** Hard pause. Use sparingly – prefer condition-based waits where possible. */
    public static void sleep(Duration duration) {
        try {
            log.debug("Sleeping for {}ms", duration.toMillis());
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
