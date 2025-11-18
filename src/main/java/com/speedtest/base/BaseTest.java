package com.speedtest.base;

import com.speedtest.utils.ConfigReader;
import com.speedtest.utils.DriverFactory;
import com.speedtest.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class BaseTest {

    public WebDriver driver;

    @Parameters("browser")
    @BeforeClass(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚀 Setting Up Test Environment");
        System.out.println("=".repeat(60));

        driver = DriverFactory.initDriver(browser);
        System.out.println("✅ Browser: " + browser);
    }

    @AfterMethod
    public void captureScreenshotOnFailure(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            System.out.println("❌ Test Failed: " + result.getName());
            ScreenshotUtil.captureScreenshot(driver, result.getName());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            System.out.println("✅ Test Passed: " + result.getName());
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🧹 Cleaning Up");
        System.out.println("=".repeat(60));
        DriverFactory.quitDriver();
    }
}