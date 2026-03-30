package com.valorx.framework.pages;

import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.base.Loadable;
import lombok.extern.slf4j.Slf4j;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

/**
 * "What would you like to create?" popup shown after clicking "Add New".
 *
 * <pre>
 *   container : div.popup-box
 *   grid btn  : button.option-card[data-type="gridWizard"]
 *   matrix btn: button.option-card[data-type="matrixWizard"]
 *   close btn : img.close-button
 * </pre>
 */
@Slf4j
public class AddNewPopupPage implements Loadable<AddNewPopupPage> {

    private final SelenideElement popupBox     = $("div.popup-box");
    private final SelenideElement gridButton   = $("button.option-card[data-type='gridWizard']");
    private final SelenideElement matrixButton  = $("button.option-card[data-type='matrixWizard']");
    private final SelenideElement closeButton  = $("img.close-button");

    @Override
    public AddNewPopupPage waitUntilLoaded() {
        log.info("[AddNewPopupPage] Waiting until popup is visible...");
        popupBox.shouldBe(visible);
        gridButton.shouldBe(visible);
        log.info("[AddNewPopupPage] Popup loaded.");
        return this;
    }

    @Override
    public void shouldNotBeVisible() {
        log.info("[AddNewPopupPage] Asserting popup is no longer visible...");
        popupBox.should(disappear);
    }

    /**
     * Clicks the Grid option card. The wizard opens — call
     * {@code gridDetailsPage.waitUntilLoaded()} next.
     */
    public AddNewPopupPage clickGrid() {
        log.info("[AddNewPopupPage] Clicking 'Grid'");
        gridButton.click();
        return this;
    }

    /**
     * Clicks the Matrix option card (locked unless add-on is enabled).
     */
    public AddNewPopupPage clickMatrix() {
        log.info("[AddNewPopupPage] Clicking 'Matrix'");
        matrixButton.click();
        return this;
    }

    /**
     * Closes the popup via the X button.
     */
    public AddNewPopupPage close() {
        log.info("[AddNewPopupPage] Closing popup");
        closeButton.click();
        return this;
    }
}
