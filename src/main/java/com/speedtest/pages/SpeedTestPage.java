package com.speedtest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for Fast.com speed test page
 */
public class SpeedTestPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By speedValueLocator = By.id("speed-value");
    private By speedUnitsLocator = By.id("speed-units");
    private By showMoreButton = By.xpath("//a[contains(text(),'Show more info')]");
    private By uploadSpeedLocator = By.id("upload-value");
    private By latencyValueLocator = By.id("latency-value");

    public SpeedTestPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    /**
     * Navigate to Fast.com
     */
    public void navigateToFastCom() {
        driver.get("https://fast.com/");
        System.out.println("✅ Navigated to Fast.com");
    }

    /**
     * Wait for speed test to start
     */
    public void waitForTestToStart() {
        wait.until(ExpectedConditions.presenceOfElementLocated(speedValueLocator));
        System.out.println("✅ Speed test started");
    }

    /**
     * Get current download speed
     */
    public String getCurrentSpeed() {
        try {
            WebElement speedValue = driver.findElement(speedValueLocator);
            WebElement speedUnit = driver.findElement(speedUnitsLocator);
            return speedValue.getText() + " " + speedUnit.getText();
        } catch (Exception e) {
            return "0 Mbps";
        }
    }

    /**
     * Wait for test to complete and monitor progress
     */
    public void waitForTestCompletion() {
        System.out.println("\n⏳ Running speed test...");

        int maxAttempts = 60; // 60 seconds timeout
        int attempts = 0;

        while (attempts < maxAttempts) {
            try {
                WebElement speedValueElement = driver.findElement(speedValueLocator);
                String className = speedValueElement.getAttribute("class");
                String currentSpeed = getCurrentSpeed();

                System.out.println("📊 Current speed: " + currentSpeed);

                // Check if test is complete
                if (className != null && className.contains("succeeded")) {
                    System.out.println("✅ Speed test completed!");
                    break;
                }

                Thread.sleep(1000);
                attempts++;

            } catch (Exception e) {
                System.out.println("⚠️ Error reading speed: " + e.getMessage());
                break;
            }
        }

        if (attempts >= maxAttempts) {
            System.out.println("⚠️ Test timeout - using current results");
        }
    }

    /**
     * Get final download speed
     */
    public String getFinalDownloadSpeed() {
        try {
            Thread.sleep(2000); // Wait for final value to stabilize
            WebElement speedValue = driver.findElement(speedValueLocator);
            WebElement speedUnit = driver.findElement(speedUnitsLocator);
            return speedValue.getText() + " " + speedUnit.getText();
        } catch (Exception e) {
            System.out.println("❌ Failed to get final speed: " + e.getMessage());
            return "N/A";
        }
    }

    /**
     * Get speed as numeric value (for assertions)
     */
    public double getSpeedValue() {
        try {
            WebElement speedValue = driver.findElement(speedValueLocator);
            String speedText = speedValue.getText().trim();
            return Double.parseDouble(speedText);
        } catch (Exception e) {
            System.out.println("⚠️ Could not parse speed value: " + e.getMessage());
            return 0.0;
        }
    }

    /**
     * Click "Show more info" to see upload and latency
     */
    public void showMoreInfo() {
        try {
            WebElement showMore = wait.until(ExpectedConditions.elementToBeClickable(showMoreButton));
            showMore.click();
            Thread.sleep(2000);
            System.out.println("✅ Showing additional metrics");
        } catch (Exception e) {
            System.out.println("ℹ️ Could not show more info (may not be available yet)");
        }
    }

    /**
     * Get upload speed (if available)
     */
    public String getUploadSpeed() {
        try {
            WebElement uploadValue = driver.findElement(uploadSpeedLocator);
            return uploadValue.getText() + " Mbps";
        } catch (Exception e) {
            return "N/A";
        }
    }

    /**
     * Get latency (if available)
     */
    public String getLatency() {
        try {
            WebElement latencyValue = driver.findElement(latencyValueLocator);
            return latencyValue.getText() + " ms";
        } catch (Exception e) {
            return "N/A";
        }
    }

    /**
     * Get complete speed test results
     */
    public SpeedTestResult getResults() {
        String download = getFinalDownloadSpeed();
        String upload = getUploadSpeed();
        String latency = getLatency();

        return new SpeedTestResult(download, upload, latency);
    }

    /**
     * Inner class to hold test results
     */
    public static class SpeedTestResult {
        private String downloadSpeed;
        private String uploadSpeed;
        private String latency;

        public SpeedTestResult(String downloadSpeed, String uploadSpeed, String latency) {
            this.downloadSpeed = downloadSpeed;
            this.uploadSpeed = uploadSpeed;
            this.latency = latency;
        }

        public String getDownloadSpeed() {
            return downloadSpeed;
        }

        public String getUploadSpeed() {
            return uploadSpeed;
        }

        public String getLatency() {
            return latency;
        }

        @Override
        public String toString() {
            return String.format("Download: %s | Upload: %s | Latency: %s",
                    downloadSpeed, uploadSpeed, latency);
        }
    }
}