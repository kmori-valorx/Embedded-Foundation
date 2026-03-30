package com.valorx.framework.pages;

import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.base.Loadable;
import lombok.extern.slf4j.Slf4j;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

@Slf4j
public class Toast implements Loadable<Toast> {

    private final SelenideElement container = $(".slds-theme--success");
    private final SelenideElement title     = container.$(".toastTitle");

    public Toast successToastShouldBeVisible() {
        log.info("[Toast] Asserting success toast is visible");
        container.shouldBe(visible);
        title.shouldHave(text("Success"));
        return this;
    }

    @Override
    public Toast waitUntilLoaded() {
        container.shouldBe(visible);
        return this;
    }
}
