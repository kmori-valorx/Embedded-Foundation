package com.valorx.framework.pages.wizard;

import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.base.Loadable;
import com.valorx.framework.pages.components.DropdownMenu;
import com.valorx.framework.utils.ElementActions;
import lombok.extern.slf4j.Slf4j;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.sleep;

@Slf4j
public class GridDetailsPage implements Loadable<GridDetailsPage> {

    private final DropdownMenu  dropdownMenu                    = new DropdownMenu();

    private final SelenideElement gridDetailsContainer          = $x("//valorxwave-grid-wizard");
    private final SelenideElement progressBar                   = $x("//valorxwave-grid-wizard-progress-bar");
    private final SelenideElement searchInput                   = $x("//valorxwave-grid-wizard //input[contains(@class,'search-input')]");
    private final SelenideElement salesforceListViewDropdownBtn = $x("//*[@class='second-container']//button");
    private final SelenideElement gridName                      = $x("//input[@label='Global View Name']");
    private final SelenideElement nextButton                    = $x("//button[contains(@id,'gridWizarSubmitBtn')]");

    @Override
    public GridDetailsPage waitUntilLoaded() {
        log.info("[GridDetailsPage] Waiting until loaded...");
        gridDetailsContainer.shouldBe(visible);
        progressBar.shouldBe(visible);
        log.info("[GridDetailsPage] Loaded.");
        return this;
    }

    public GridDetailsPage enterTextInSearchObjectsInput(String text) {
        log.info("[GridDetailsPage] Entering search text: {}", text);
        searchInput.click();
        searchInput.clear();
        ElementActions.typeLetterByLetter(searchInput, text);
        return this;
    }

    public GridDetailsPage selectObject(String objectName) {
        log.info("[GridDetailsPage] Selecting object: {}", objectName);
        sleep(500);
        $x("//*[@data-objectlabel='" + objectName + "']").click();
        return this;
    }

    public GridDetailsPage selectSalesforceListView(String listViewName) {
        log.info("[GridDetailsPage] Selecting Salesforce List View: {}", listViewName);
        if (!salesforceListViewDropdownBtn.$x("./span").getText().equals(listViewName)) {
            sleep(500);
            if (!dropdownMenu.isDropdownMenuVisible()) {
                salesforceListViewDropdownBtn.click();
            }
            dropdownMenu.selectOptionFromDropdownMenu(listViewName)
                        .shouldNotBeVisible();
        }
        return this;
    }

    public GridDetailsPage enterGridName(String name) {
        log.info("[GridDetailsPage] Entering grid name: {}", name);
        sleep(1000);
        gridName.click();
        gridName.clear();
        gridName.setValue(name);
        return this;
    }

    public GridDetailsPage clickOnNextButton() {
        log.info("[GridDetailsPage] Clicking Next");
        nextButton.click();
        return this;
    }
}
