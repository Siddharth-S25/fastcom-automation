package com.speedtest.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {
    private static final String SCREENSHOT_FOLDER = "test-output/screenshots/";

    public static String captureScreenshot(WebDriver driver, String testName) {
        new File(SCREENSHOT_FOLDER).mkdirs();

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = testName + "_" + timestamp + ".png";
        String filePath = SCREENSHOT_FOLDER + fileName;

        try {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile, new File(filePath));
            System.out.println("📸 Screenshot saved: " + filePath);
            return filePath;
        } catch (Exception e) {
            System.err.println("❌ Screenshot failed: " + e.getMessage());
            return null;
        }
    }
}