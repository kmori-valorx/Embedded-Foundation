package com.valorx.framework.pages.components;

import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.base.Loadable;
import lombok.extern.slf4j.Slf4j;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

@Slf4j
public class DropdownMenu implements Loadable<DropdownMenu> {

    private final SelenideElement container = $x("//*[contains(@class,'dropdown-menu show')]");

    public boolean isDropdownMenuVisible() {
        return container.is(visible);
    }

    public DropdownMenu selectOptionFromDropdownMenu(String optionLabel) {
        log.info("[DropdownMenu] Selecting option: {}", optionLabel);
        SelenideElement option = container.$x(".//*[@data-label='" + optionLabel + "']");
        option.click();
        return this;
    }

    @Override
    public DropdownMenu waitUntilLoaded() {
        container.shouldBe(visible);
        return this;
    }

    @Override
    public void shouldNotBeVisible() {
        container.shouldNotBe(visible);
    }
}
