package com.valorx.framework.base;

import com.codeborne.selenide.Configuration;
import com.valorx.framework.config.ConfigManager;
import com.valorx.framework.driver.DriverManager;
import com.valorx.framework.managers.NavigationManager;
import com.valorx.framework.pages.AddNewPopupPage;
import com.valorx.framework.pages.Toast;
import com.valorx.framework.pages.WaveDashboardPage;
import com.valorx.framework.pages.wizard.DisplayOptionsPage;
import com.valorx.framework.pages.wizard.FieldPickerPage;
import com.valorx.framework.pages.wizard.FieldsPage;
import com.valorx.framework.pages.wizard.FiltersPage;
import com.valorx.framework.pages.wizard.GridActionsPage;
import com.valorx.framework.pages.wizard.GridDetailsPage;
import com.valorx.framework.pages.wizard.PermissionsPage;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

/**
 * Root TestNG base class — every test class must extend this.
 *
 * <p>All shared page objects are declared here as {@code protected} fields
 * so test classes access them directly without instantiation.
 */
@Slf4j
public abstract class TestBase {

    // ── Page objects — access directly in test methods ────────────────────────
    protected WaveDashboardPage  waveDashboardPage  = new WaveDashboardPage();
    protected AddNewPopupPage    addNewPopupPage    = new AddNewPopupPage();
    protected Toast              toast              = new Toast();
    protected GridDetailsPage    gridDetailsPage    = new GridDetailsPage();
    protected FieldsPage         fieldsPage         = new FieldsPage();
    protected FieldPickerPage    fieldPickerPage    = new FieldPickerPage();
    protected FiltersPage        filtersPage        = new FiltersPage();
    protected DisplayOptionsPage displayOptionsPage = new DisplayOptionsPage();
    protected GridActionsPage    gridActionsPage    = new GridActionsPage();
    protected PermissionsPage    permissionsPage    = new PermissionsPage();

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        log.info("=== [TestBase] setUp → {} ===", getClass().getSimpleName());

        ConfigManager cfg = ConfigManager.get();
        Configuration.timeout = Duration.ofSeconds(cfg.getTimeout()).toMillis();

        DriverManager.init();
        NavigationManager.openApplication();

        log.info("=== [TestBase] setUp complete ===");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        log.info("=== [TestBase] tearDown → {} ===", getClass().getSimpleName());
        DriverManager.quit();
    }
}
