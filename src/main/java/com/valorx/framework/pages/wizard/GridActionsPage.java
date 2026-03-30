package com.valorx.framework.pages.wizard;

import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.base.Loadable;
import lombok.extern.slf4j.Slf4j;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

@Slf4j
public class GridActionsPage implements Loadable<GridActionsPage> {

    private final SelenideElement actionsContainer = $x("//valorxwave-row-actions");
    private final SelenideElement nextButton       = actionsContainer.$x(".//button[text()='Next']");

    @Override
    public GridActionsPage waitUntilLoaded() {
        log.info("[GridActionsPage] Waiting until loaded...");
        actionsContainer.shouldBe(visible);
        log.info("[GridActionsPage] Loaded.");
        return this;
    }

    public GridActionsPage clickOnNextButton() {
        log.info("[GridActionsPage] Clicking Next");
        nextButton.click();
        return this;
    }
}
