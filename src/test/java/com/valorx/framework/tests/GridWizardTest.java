package com.valorx.framework.tests;

import com.valorx.framework.base.TestBase;
import com.valorx.framework.managers.NavigationManager;
import org.testng.annotations.Test;

public class GridWizardTest extends TestBase {

    @Test(description = "Create a new Grid end-to-end via the Grid Wizard")
    public void testCreateGrid() {

        // ── Navigate to Wave Dashboard ──────────────────────────────────────────
        NavigationManager.navigateTo("/lightning/n/valorxwave__Dashboard");

        waveDashboardPage.waitUntilLoaded()
                         .clickAddNew();

        // ── "What would you like to create?" popup ─────────────────────────
        addNewPopupPage.waitUntilLoaded()
                       .clickGrid();

        // ── Step 1: Grid Details ────────────────────────────────────────
        gridDetailsPage.waitUntilLoaded()
                       .enterTextInSearchObjectsInput("Account")
                       .selectObject("Account")
                       .selectSalesforceListView("All Accounts")
                       .enterGridName("Test Grid")
                       .clickOnNextButton();

        // ── Step 2: Fields ──────────────────────────────────────────────
        fieldsPage.switchToIframe()
                  .waitUntilLoaded();

        if (!fieldPickerPage.isVisible()) {
            fieldsPage.clickOnAddFieldsButton();
        }

        fieldPickerPage.waitUntilLoaded()
                       .selectField("Account Name")
                       .selectField("Account Description")
                       .clickOnUpdateFieldsButton()
                       .shouldNotBeVisible();

        fieldsPage.clickOnNextButton();

        // ── Step 3: Filters ─────────────────────────────────────────────
        filtersPage.waitUntilLoaded()
                   .clickOnNextButton();

        // ── Step 4: Display Options ──────────────────────────────────────
        displayOptionsPage.waitUntilLoaded()
                          .clickOnNextButton();

        // ── Step 5: Grid Actions ────────────────────────────────────────
        gridActionsPage.waitUntilLoaded()
                       .clickOnNextButton();

        // ── Step 6: Permissions ─────────────────────────────────────────
        permissionsPage.waitUntilLoaded()
                       .clickOnSaveAndSurfButton();

        // ── Verify success ──────────────────────────────────────────────
        toast.successToastShouldBeVisible();
    }
}
