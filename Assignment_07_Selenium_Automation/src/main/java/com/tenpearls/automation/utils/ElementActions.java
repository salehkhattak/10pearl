package com.tenpearls.automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Assignment No. 7 — Task 5: Reusable Custom Commands & UI Action Utilities
 * Centralizes explicit waits, element clicks, text entry, dropdown handling,
 * and state assertions to eliminate boilerplate across Page Object classes.
 */
public class ElementActions {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        int waitSeconds = ConfigReader.getInt("explicit.wait.seconds");
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitSeconds));
    }

    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public List<WebElement> waitForAllVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public boolean waitForInvisibility(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public boolean waitForUrlContains(String expectedFragment) {
        return wait.until(ExpectedConditions.urlContains(expectedFragment));
    }

    public void clickElement(By locator) {
        waitForClickable(locator).click();
    }

    public void enterText(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        if (text != null && !text.isEmpty()) {
            element.sendKeys(text);
        }
    }

    public String getElementText(By locator) {
        return waitForVisibility(locator).getText().trim();
    }

    public String getAttributeValue(By locator, String attributeName) {
        return waitForVisibility(locator).getAttribute(attributeName);
    }

    public boolean isElementDisplayed(By locator) {
        try {
            List<WebElement> matches = driver.findElements(locator);
            return !matches.isEmpty() && matches.get(0).isDisplayed();
        } catch (NoSuchElementException | TimeoutException e) {
            return false;
        }
    }

    public boolean isElementVisibleAfterWait(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isElementEnabled(By locator) {
        return waitForVisibility(locator).isEnabled();
    }

    public void selectDropdownByVisibleText(By locator, String visibleText) {
        WebElement dropdownElement = waitForVisibility(locator);
        Select select = new Select(dropdownElement);
        select.selectByVisibleText(visibleText);
    }

    public void selectDropdownByValue(By locator, String value) {
        WebElement dropdownElement = waitForVisibility(locator);
        Select select = new Select(dropdownElement);
        select.selectByValue(value);
    }

    public String getSelectedDropdownOption(By locator) {
        WebElement dropdownElement = waitForVisibility(locator);
        Select select = new Select(dropdownElement);
        return select.getFirstSelectedOption().getText().trim();
    }

    public void scrollToElement(By locator) {
        WebElement element = waitForVisibility(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});",
                element
        );
    }
}
