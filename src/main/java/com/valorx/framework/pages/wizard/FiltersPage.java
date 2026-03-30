package com.valorx.framework.pages.wizard;

import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.base.Loadable;
import lombok.extern.slf4j.Slf4j;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;

@Slf4j
public class FiltersPage implements Loadable<FiltersPage> {

    private final SelenideElement filtersContainer = $("[data-testid='wave-toolbox-filter-overlay-container']");
    private final SelenideElement nextButton       = $("[data-testid='btn-wizard-next']");

    @Override
    public FiltersPage waitUntilLoaded() {
        log.info("[FiltersPage] Waiting until loaded...");
        filtersContainer.shouldBe(visible);
        log.info("[FiltersPage] Loaded.");
        return this;
    }

    public FiltersPage clickOnNextButton() {
        log.info("[FiltersPage] Clicking Next");
        sleep(500);
        nextButton.click();
        return this;
    }
}
