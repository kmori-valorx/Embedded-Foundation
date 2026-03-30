package com.valorx.framework.pages.wizard;

import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.base.Loadable;
import lombok.extern.slf4j.Slf4j;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

@Slf4j
public class DisplayOptionsPage implements Loadable<DisplayOptionsPage> {

    private final SelenideElement conditionsFormattingContainer = $x("//app-display-options");
    private final SelenideElement nextButton                   = $x("//button[normalize-space()='Next']");

    @Override
    public DisplayOptionsPage waitUntilLoaded() {
        log.info("[DisplayOptionsPage] Waiting until loaded...");
        conditionsFormattingContainer.shouldBe(visible);
        log.info("[DisplayOptionsPage] Loaded.");
        return this;
    }

    public DisplayOptionsPage clickOnNextButton() {
        log.info("[DisplayOptionsPage] Clicking Next");
        nextButton.click();
        return this;
    }
}
