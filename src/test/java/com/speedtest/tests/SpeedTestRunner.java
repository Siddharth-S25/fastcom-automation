package com.speedtest.tests;

import com.speedtest.base.BaseTest;
import com.speedtest.pages.SpeedTestPage;
import com.speedtest.pages.SpeedTestPage.SpeedTestResult;
import com.speedtest.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Test class for Fast.com speed testing
 */
public class SpeedTestRunner extends BaseTest {

    /**
     * Test 1: Basic speed test - Download only
     */
    @Test(priority = 1, description = "Run basic internet speed test")
    public void testBasicSpeedTest() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚀 TEST: Basic Speed Test");
        System.out.println("=".repeat(60));

        SpeedTestPage speedTest = new SpeedTestPage(driver);

        // Navigate to Fast.com
        speedTest.navigateToFastCom();

        // Wait for test to start
        speedTest.waitForTestToStart();

        // Monitor test progress
        speedTest.waitForTestCompletion();

        // Get final results
        String finalSpeed = speedTest.getFinalDownloadSpeed();
        double speedValue = speedTest.getSpeedValue();

        // Display results
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📊 SPEED TEST RESULTS");
        System.out.println("=".repeat(60));
        System.out.println("⬇️  Download Speed: " + finalSpeed);
        System.out.println("🕐 Test Time: " + new SimpleDateFormat("HH:mm:ss").format(new Date()));
        System.out.println("=".repeat(60));

        // Assertions
        Assert.assertTrue(speedValue > 0, "Speed should be greater than 0");
        System.out.println("✅ Test passed: Speed is " + finalSpeed);
    }

    /**
     * Test 2: Complete speed test with upload and latency
     */
    @Test(priority = 2, description = "Run complete speed test with all metrics", enabled = false)
    public void testCompleteSpeedTest() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚀 TEST: Complete Speed Test (Download + Upload + Latency)");
        System.out.println("=".repeat(60));

        SpeedTestPage speedTest = new SpeedTestPage(driver);

        // Navigate and run test
        speedTest.navigateToFastCom();
        speedTest.waitForTestToStart();
        speedTest.waitForTestCompletion();

        // Try to show more info
        speedTest.showMoreInfo();

        // Get all results
        SpeedTestResult results = speedTest.getResults();

        // Display complete results
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📊 COMPLETE SPEED TEST RESULTS");
        System.out.println("=".repeat(60));
        System.out.println("⬇️  Download: " + results.getDownloadSpeed());
        System.out.println("⬆️  Upload:   " + results.getUploadSpeed());
        System.out.println("📡 Latency:  " + results.getLatency());
        System.out.println("🕐 Time:     " + new SimpleDateFormat("HH:mm:ss").format(new Date()));
        System.out.println("=".repeat(60));

        // Assertion
        double speedValue = speedTest.getSpeedValue();
        Assert.assertTrue(speedValue > 0, "Download speed should be greater than 0");

        System.out.println("✅ Complete test passed");
    }

    /**
     * Test 3: Verify minimum speed threshold
     */
    @Test(priority = 3, description = "Verify speed meets minimum threshold")
    public void testMinimumSpeedThreshold() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚀 TEST: Minimum Speed Threshold Check");
        System.out.println("=".repeat(60));

        // Get minimum speed from config (default: 5 Mbps)
        double minSpeed = Double.parseDouble(
                ConfigReader.getProperty("min.speed.mbps", "5.0")
        );

        System.out.println("📏 Minimum expected speed: " + minSpeed + " Mbps");

        SpeedTestPage speedTest = new SpeedTestPage(driver);

        // Run speed test
        speedTest.navigateToFastCom();
        speedTest.waitForTestToStart();
        speedTest.waitForTestCompletion();

        // Get results
        String finalSpeed = speedTest.getFinalDownloadSpeed();
        double speedValue = speedTest.getSpeedValue();

        // Display results
        System.out.println("\n📊 Measured speed: " + finalSpeed);

        // Assertion with custom message
        Assert.assertTrue(
                speedValue >= minSpeed,
                String.format("Speed %.2f Mbps is below minimum threshold of %.2f Mbps",
                        speedValue, minSpeed)
        );

        if (speedValue >= minSpeed * 2) {
            System.out.println("🚀 Excellent! Speed is " +
                    String.format("%.0f%%", (speedValue/minSpeed) * 100) +
                    " of minimum threshold");
        } else {
            System.out.println("✅ Good. Speed meets minimum requirements");
        }

        System.out.println("=".repeat(60));
    }

    /**
     * Test 4: Quick speed check (for scheduled monitoring)
     */
    @Test(priority = 4, description = "Quick speed check for monitoring")
    public void testQuickSpeedCheck() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("⚡ QUICK SPEED CHECK");
        System.out.println("=".repeat(60));

        SpeedTestPage speedTest = new SpeedTestPage(driver);

        // Run test
        speedTest.navigateToFastCom();
        speedTest.waitForTestToStart();
        speedTest.waitForTestCompletion();

        // Get results
        String finalSpeed = speedTest.getFinalDownloadSpeed();
        double speedValue = speedTest.getSpeedValue();
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        // Log for monitoring
        System.out.println("📊 " + timestamp + " | Speed: " + finalSpeed);

        // Basic assertion
        Assert.assertTrue(speedValue > 0, "Speed test completed successfully");

        System.out.println("=".repeat(60));
    }
}