package com.tenpearls.automation.pages;

import com.tenpearls.automation.utils.ElementActions;
import org.openqa.selenium.WebDriver;

/**
 * Base Page Object providing shared WebDriver and reusable ElementActions
 * across all application pages in the Page Object Model hierarchy.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final ElementActions actions;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getBrowserTitle() {
        return driver.getTitle();
    }
}
