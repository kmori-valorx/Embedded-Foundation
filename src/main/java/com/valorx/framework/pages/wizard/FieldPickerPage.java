package com.valorx.framework.pages.wizard;

import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.base.Loadable;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

@Slf4j
public class FieldPickerPage implements Loadable<FieldPickerPage> {

    private final SelenideElement container          = $x("//vx-field-picker");
    private final SelenideElement updateFieldsButton = $x("//button//*[contains(text(),'Update Fields')]");

    public boolean isVisible() {
        return container.is(visible, Duration.ofSeconds(2));
    }

    @Override
    public FieldPickerPage waitUntilLoaded() {
        log.info("[FieldPickerPage] Waiting until loaded...");
        container.shouldBe(visible);
        log.info("[FieldPickerPage] Loaded.");
        return this;
    }

    @Override
    public void shouldNotBeVisible() {
        log.info("[FieldPickerPage] Asserting panel is closed...");
        container.shouldNotBe(visible, Duration.ofSeconds(5));
    }

    public FieldPickerPage selectField(String fieldName) {
        log.info("[FieldPickerPage] Selecting field: {}", fieldName);
        FieldPickerRow row = new FieldPickerRow(fieldName);
        row.clickOnCheckbox();
        return this;
    }

    public FieldPickerPage clickOnUpdateFieldsButton() {
        log.info("[FieldPickerPage] Clicking Update Fields");
        updateFieldsButton.click();
        return this;
    }

    // ── Inner Row class ──────────────────────────────────────────────────────

    public static class FieldPickerRow {

        private final SelenideElement rowContainer;
        private final By checkIconBy = By.xpath(".//*[@data-testid='table-field-item-checkbox'] //checkicon");

        public FieldPickerRow(String fieldName) {
            this.rowContainer = $x("//label[starts-with(@for,'fp-') and .//*[@data-testid='table-field-item-name' and normalize-space()='" + fieldName + "']]");
            this.rowContainer.shouldBe(visible);
        }

        public boolean isCheckboxSelected() {
            return rowContainer.$(checkIconBy).is(visible);
        }

        public void clickOnCheckbox() {
            rowContainer.$x(".//p-checkbox/div").scrollIntoView(true).click();
        }
    }
}
