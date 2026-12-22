package com.tenpearls.automation.base;

import com.tenpearls.automation.pages.LoginPage;
import com.tenpearls.automation.utils.ConfigReader;
import com.tenpearls.automation.utils.DriverFactory;
import com.tenpearls.automation.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base TestNG lifecycle class handling WebDriver startup, base URL navigation,
 * automatic failure screenshot capture, and clean browser teardown.
 */
public abstract class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverFactory.initDriver();
        driver.get(ConfigReader.get("base.url"));
        loginPage = new LoginPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE && driver != null) {
                String path = ScreenshotUtils.captureScreenshot(driver, result.getMethod().getMethodName());
                if (path != null) {
                    System.out.println("[SCREENSHOT] Saved failure screenshot: " + path);
                }
            }
        } finally {
            DriverFactory.quitDriver();
        }
    }
}
