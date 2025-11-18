# ⚡ Fast.com Speed Test Automation

![Build Status](https://img.shields.io/badge/build-passing-brightgreen)
![Java](https://img.shields.io/badge/Java-17-blue)
![Selenium](https://img.shields.io/badge/Selenium-4.23.0-green)

Automated internet speed testing using Fast.com with Jenkins CI/CD integration.

## 🎯 Project Overview

This project automates internet speed testing using Selenium WebDriver and Fast.com. Tests can be scheduled to run hourly via Jenkins, providing continuous monitoring of internet connectivity and performance.

## ✨ Features

- ✅ **Automated Speed Testing** - Measures download speed automatically
- ✅ **Jenkins Integration** - Scheduled hourly execution
- ✅ **Threshold Monitoring** - Alerts when speed drops below minimum
- ✅ **Screenshot Capture** - Saves evidence on test failure
- ✅ **TestNG Reporting** - Professional test reports
- ✅ **Page Object Model** - Clean, maintainable code structure
- ✅ **Configurable** - Easy to adjust thresholds and settings

## 🛠 Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Programming Language |
| Selenium WebDriver | 4.23.0 | Browser Automation |
| TestNG | 7.10.2 | Testing Framework |
| Maven | 3.9+ | Build Tool |
| Jenkins | Latest | CI/CD Pipeline |
| WebDriverManager | 5.9.2 | Driver Management |

## 📁 Project Structure

```
fastcom-automation/
├── src/
│   ├── main/java/com/speedtest/
│   │   ├── base/
│   │   │   └── BaseTest.java
│   │   ├── pages/
│   │   │   └── SpeedTestPage.java
│   │   └── utils/
│   │       ├── ConfigReader.java
│   │       ├── DriverFactory.java
│   │       └── ScreenshotUtil.java
│   └── test/
│       ├── java/com/speedtest/tests/
│       │   └── SpeedTestRunner.java
│       └── resources/
│           ├── config.properties
│           └── testng.xml
├── test-output/
│   └── screenshots/
├── Jenkinsfile
├── pom.xml
└── README.md
```

## 🚀 Quick Start

### Prerequisites
- Java JDK 17+
- Maven 3.9+
- Chrome browser
- Git

### Installation

```bash
# 1. Clone repository
git clone https://github.com/YOUR_USERNAME/fastcom-automation.git
cd fastcom-automation

# 2. Install dependencies
mvn clean install

# 3. Run tests
mvn test
```

## 🧪 Running Tests

### Run all tests
```bash
mvn clean test
```

### Run specific test
```bash
mvn test -Dtest=SpeedTestRunner#testBasicSpeedTest
```

### Run with different browser
```bash
mvn test -Dbrowser=chrome
```

### View reports
```bash
start test-output/index.html
```

## ⚙️ Configuration

Edit `src/test/resources/config.properties`:

```properties
# Browser
browser=chrome

# Speed Threshold
min.speed.mbps=5.0

# Test Settings
test.timeout.seconds=60
```

## 📊 Test Scenarios

### 1. Basic Speed Test
- Runs download speed test
- Displays real-time speed
- Validates speed > 0

### 2. Complete Speed Test
- Download speed
- Upload speed (if available)
- Latency measurement

### 3. Threshold Validation
- Checks if speed meets minimum requirement
- Fails test if below threshold
- Useful for SLA monitoring

### 4. Quick Speed Check
- Fast monitoring check
- Logs timestamp and speed
- Perfect for hourly Jenkins runs

## 🔄 Jenkins CI/CD Setup

### 1. Install Jenkins
```bash
# Download from: https://www.jenkins.io/download/
# Install and configure JDK 17 + Maven
```

### 2. Create Pipeline Job
- New Item → Pipeline
- Pipeline script from SCM
- Git repository URL
- Script path: `Jenkinsfile`

### 3. Schedule Tests
The Jenkinsfile includes hourly scheduling:
```groovy
triggers {
    cron('0 * * * *')  // Every hour
}
```

### 4. View Results
- Test Results → TestNG report
- Workspace → Screenshots
- Build artifacts → All test outputs

## 📈 Jenkins Dashboard

After setup, Jenkins will show:
- **Build history** - Pass/Fail trends
- **Test results** - Speed over time
- **Screenshots** - Visual evidence
- **Console output** - Detailed logs

## 🎓 Use Cases

1. **Home Network Monitoring**
    - Schedule hourly tests
    - Track speed degradation
    - Alert on slow speeds

2. **ISP SLA Validation**
    - Prove speed issues
    - Collect evidence
    - Track trends

3. **Performance Baseline**
    - Establish normal speeds
    - Detect anomalies
    - Plan upgrades

4. **Learning Project**
    - Practice Selenium
    - Learn CI/CD
    - Portfolio piece

## 🐛 Troubleshooting

### Test Times Out
```
Solution: Increase timeout in config.properties
test.timeout.seconds=120
```

### Browser Not Found
```
Solution: Install Chrome or use headless mode
ChromeOptions options = new ChromeOptions();
options.addArguments("--headless");
```

### Jenkins Build Fails
```
Check:
1. JDK 17 configured in Jenkins Tools
2. Maven configured in Jenkins Tools
3. Chrome installed on Jenkins server
```

## 📝 Sample Output

```
=============================================================
🚀 TEST: Basic Speed Test
=============================================================
✅ Navigated to Fast.com
✅ Speed test started

⏳ Running speed test...
📊 Current speed: 15 Mbps
📊 Current speed: 45 Mbps
📊 Current speed: 78 Mbps
📊 Current speed: 95 Mbps
✅ Speed test completed!

=============================================================
📊 SPEED TEST RESULTS
=============================================================
⬇️  Download Speed: 95 Mbps
🕐 Test Time: 14:30:45
=============================================================
✅ Test passed: Speed is 95 Mbps
```

## 🤝 Contributing

Contributions welcome! Please:
1. Fork the repository
2. Create feature branch
3. Make your changes
4. Submit pull request

## 📄 License

MIT License - feel free to use for learning and projects

## 👤 Author

**Your Name**
- GitHub: [@yourusername](https://github.com/yourusername)
- LinkedIn: [Your Profile](https://linkedin.com/in/yourprofile)

## 🙏 Acknowledgments

- Fast.com for the speed test service
- Selenium community
- TestNG framework

## 📞 Support

For questions or issues:
- Open an issue on GitHub
- Email: your-email@example.com

---

**⭐ If you find this helpful, please star the repository!**

---

## 💡 Interview Talking Points

**"Tell me about this project"**
> "I automated internet speed testing using Selenium and Fast.com. The framework uses Page Object Model for maintainability and TestNG for test execution. I integrated it with Jenkins for continuous monitoring, with tests running every hour. If speed drops below a configurable threshold, the system captures a screenshot and marks the build as unstable. This demonstrates my ability to automate monitoring tasks and implement CI/CD pipelines for non-traditional testing scenarios."

**"Why automate speed tests?"**
> "Speed testing automation serves multiple purposes: ISP SLA validation, network performance monitoring, and debugging connectivity issues. By running tests hourly through Jenkins, we create a historical dataset that helps identify patterns, peak congestion times, and service degradation. It's also a practical example of using test automation for infrastructure monitoring."

**"What challenges did you face?"**
> "The main challenge was handling the asynchronous nature of speed tests - waiting for results without fixed timeouts. I solved this by monitoring the DOM for class changes that indicate test completion. Also, Fast.com uses dynamic content loading, so I implemented explicit waits and retry mechanisms for robust test execution."