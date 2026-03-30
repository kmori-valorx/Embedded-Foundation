package com.valorx.framework.pages;

import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.base.Loadable;
import com.valorx.framework.utils.FrameUtils;
import lombok.extern.slf4j.Slf4j;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

@Slf4j
public class WaveDashboardPage implements Loadable<WaveDashboardPage> {

    private final SelenideElement addNewButton = $("button.add-new-button");

    @Override
    public WaveDashboardPage waitUntilLoaded() {
        log.info("[WaveDashboardPage] Waiting until loaded...");
        FrameUtils.switchToDefaultContent();
        addNewButton.shouldBe(visible);
        log.info("[WaveDashboardPage] Loaded.");
        return this;
    }

    /**
     * Clicks the "Add New" button. The popup appears — call
     * {@code addNewPopupPage.waitUntilLoaded()} next.
     */
    public WaveDashboardPage clickAddNew() {
        log.info("[WaveDashboardPage] Clicking 'Add New'");
        addNewButton.click();
        return this;
    }
}
