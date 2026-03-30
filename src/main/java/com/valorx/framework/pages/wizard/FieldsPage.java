package com.valorx.framework.pages.wizard;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.base.Loadable;
import lombok.extern.slf4j.Slf4j;

import static com.codeborne.selenide.CollectionCondition.textsInAnyOrder;
import static com.codeborne.selenide.Condition.interactable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.Selenide.switchTo;

@Slf4j
public class FieldsPage implements Loadable<FieldsPage> {

    private final SelenideElement fieldsContainer   = $x("//app-wizard-field-picker");
    private final SelenideElement addFieldsButton   = $x("//*[@src='vx-global-icons/plus.svg']");
    private final SelenideElement nextButton        = $x("//button[normalize-space()='Next']");
    private final SelenideElement waveIframe        = $x("//iframe[@class='THIS full-screen']");

    private final ElementsCollection selectedFields = $$x("//*[@formcontrolname='fields'] //li/p-chip");

    public FieldsPage switchToIframe() {
        log.info("[FieldsPage] Switching to Wave iframe");
        switchTo().frame(waveIframe);
        return this;
    }

    @Override
    public FieldsPage waitUntilLoaded() {
        log.info("[FieldsPage] Waiting until loaded...");
        fieldsContainer.shouldBe(visible);
        log.info("[FieldsPage] Loaded.");
        return this;
    }

    public FieldsPage selectedFieldsShouldBe(String... values) {
        selectedFields.shouldHave(textsInAnyOrder(values));
        return this;
    }

    public FieldsPage clickOnAddFieldsButton() {
        log.info("[FieldsPage] Clicking Add Fields");
        addFieldsButton.shouldBe(visible).shouldBe(interactable);
        addFieldsButton.click();
        return this;
    }

    public FieldsPage clickOnNextButton() {
        log.info("[FieldsPage] Clicking Next");
        sleep(500);
        nextButton.click();
        return this;
    }
}
