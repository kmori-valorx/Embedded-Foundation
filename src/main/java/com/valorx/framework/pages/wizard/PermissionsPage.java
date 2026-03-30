package com.valorx.framework.pages.wizard;

import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.base.Loadable;
import lombok.extern.slf4j.Slf4j;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

@Slf4j
public class PermissionsPage implements Loadable<PermissionsPage> {

    private final SelenideElement container         = $("valorxwave-view-settings");
    private final SelenideElement saveAndSurfButton = $x("//button[text()='Save & Surf']");

    @Override
    public PermissionsPage waitUntilLoaded() {
        log.info("[PermissionsPage] Waiting until loaded...");
        container.shouldBe(visible);
        log.info("[PermissionsPage] Loaded.");
        return this;
    }

    public PermissionsPage clickOnSaveAndSurfButton() {
        log.info("[PermissionsPage] Clicking Save & Surf");
        saveAndSurfButton.click();
        return this;
    }
}
