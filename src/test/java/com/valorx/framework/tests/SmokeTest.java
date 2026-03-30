package com.valorx.framework.tests;

import com.valorx.framework.base.TestBase;
import org.testng.annotations.Test;

import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class SmokeTest extends TestBase {

    @Test
    public void printCurrentUrl() {
        String url = getWebDriver().getCurrentUrl();
        System.out.println("=== CURRENT URL: " + url + " ===");
    }
}
