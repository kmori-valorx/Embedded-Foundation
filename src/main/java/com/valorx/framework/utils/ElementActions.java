package com.valorx.framework.utils;

import com.codeborne.selenide.SelenideElement;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import static com.codeborne.selenide.Selenide.executeJavaScript;

/**
 * Reusable, low-level interactions with DOM elements.
 *
 * <p>All methods return {@code void} so they can be composed fluently inside
 * Page-Object methods without mixing interaction and assertion concerns.
 */
@Slf4j
public final class ElementActions {

    private ElementActions() {}

    // ── Click ────────────────────────────────────────────────────────────────

    public static void click(SelenideElement element) {
        log.debug("Clicking element: {}", describeElement(element));
        element.click();
    }

    /** Force-clicks via JavaScript – useful when an overlay hides the element. */
    public static void jsClick(SelenideElement element) {
        log.debug("JS-clicking element: {}", describeElement(element));
        executeJavaScript("arguments[0].click();", element.toWebElement());
    }

    // ── Input ────────────────────────────────────────────────────────────────

    public static void clearAndType(SelenideElement element, String text) {
        log.debug("Clearing and typing '{}' in: {}", text, describeElement(element));
        element.clear();
        element.sendKeys(text);
    }

    public static void typeLetterByLetter(SelenideElement element, String text) {
        log.debug("Typing letter-by-letter '{}' in: {}", text, describeElement(element));
        element.clear();
        for (char ch : text.toCharArray()) {
            element.sendKeys(String.valueOf(ch));
        }
    }

    // ── Scroll ───────────────────────────────────────────────────────────────

    public static void scrollIntoView(SelenideElement element) {
        log.debug("Scrolling into view: {}", describeElement(element));
        element.scrollIntoView(true);
    }

    public static void scrollIntoViewJs(WebElement element) {
        executeJavaScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    private static String describeElement(SelenideElement element) {
        try {
            return element.getSearchCriteria();
        } catch (Exception e) {
            return "<unknown>";
        }
    }
}
