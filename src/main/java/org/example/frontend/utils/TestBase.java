package org.example.frontend.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.example.frontend.pages.LoginPage;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

public abstract class TestBase {
    protected WebDriver driver;
    protected Properties properties;
    protected LoginPage loginPage;
    protected ExtentReports extent;
    protected ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @BeforeSuite
    public void setUpReport() {
        extent = new ExtentReports();

        // Configure HTML reporter for better visuals
        ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReports/ExtentReport.html");

        // Customize report appearance
        spark.config().setDocumentTitle("Test Automation Report");
        spark.config().setReportName("SauceDemo Test Suite");
        spark.config().setTheme(Theme.STANDARD);
        spark.config().setEncoding("utf-8");

        // Set CSS for better description visibility
        spark.config().setCss(".test-desc { font-weight: bold; color: #2c3e50; }");

        extent.attachReporter(spark);

        // Add system info
        extent.setSystemInfo("Organization", "Your Company");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Tester", System.getProperty("user.name"));
    }

    @BeforeClass
    public void setUp() {
        loadProperties();
        initializeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        this.loginPage = new LoginPage(driver);
    }

    @BeforeMethod
    public void setUpTest(Method method) {
        // Extract description from annotation or use method name
        String testName = method.getName();
        String description = getTestDescription(method);

        // Create test with name AND description
        ExtentTest extentTest = extent.createTest(testName, description);
        test.set(extentTest);

        getTest().info("Test started at: " + new Date());
    }

    private void loadProperties() {
        properties = new Properties();
        try {
            FileInputStream configFile = new FileInputStream("src/test/resources/config.properties");
            properties.load(configFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void initializeDriver() {
        String browser = properties.getProperty("browser", "chrome");
        switch (browser.toLowerCase()) {
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            case "chrome":
            default:
                driver = new ChromeDriver();
                break;
        }
    }

    protected String getProperty(String key) {
        return properties.getProperty(key);
    }

    @AfterMethod
    public void tearDownTest(ITestResult result) {
        if (getTest() == null) return;

        switch (result.getStatus()) {
            case ITestResult.SUCCESS:
                getTest().pass("✅ Test completed successfully");
                break;
            case ITestResult.FAILURE:
                getTest().fail("❌ Test failed: " + result.getThrowable().getMessage());
                // Add screenshot on failure
                takeScreenshot(result.getName());
                break;
            case ITestResult.SKIP:
                getTest().skip("⏸️ Test was skipped");
                break;
        }

        getTest().info("Test finished at: " + new Date());
    }

    private void takeScreenshot(String testName) {
        try {
            // 1. Cast driver to TakesScreenshot
            TakesScreenshot ts = (TakesScreenshot) driver;

            // 2. Capture screenshot as Base64 (recommended for ExtentReports)
            String screenshotBase64 = ts.getScreenshotAs(OutputType.BASE64);

            // 3. Attach to ExtentReport
            getTest().addScreenCaptureFromBase64String(screenshotBase64, testName);

            // 4. Log success
            getTest().info("📸 Screenshot captured: " + testName);

        } catch (Exception e) {
            getTest().warning("❌ Could not capture screenshot: " + e.getMessage());
        }
    }

    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            extent.flush();
        }
    }

    /**
     * Extracts description from @Test annotation or creates default
     */
    private String getTestDescription(Method method) {
        Test testAnnotation = method.getAnnotation(Test.class);
        if (testAnnotation != null && !testAnnotation.description().isEmpty()) {
            return testAnnotation.description();
        }

        // Generate description from method name
        return generateDescriptionFromMethodName(method.getName());
    }

    /**
     * Generates readable description from camelCase method names
     */
    private String generateDescriptionFromMethodName(String methodName) {
        if (methodName.startsWith("test")) {
            methodName = methodName.substring(4);
        }

        // Convert camelCase to readable text: "testSuccessfulLogin" -> "Successful Login"
        String readableName = methodName.replaceAll(
                String.format("%s|%s|%s",
                        "(?<=[A-Z])(?=[A-Z][a-z])",
                        "(?<=[^A-Z])(?=[A-Z])",
                        "(?<=[A-Za-z])(?=[^A-Za-z])"
                ),
                " "
        );

        return "Test " + readableName.trim();
    }

    protected ExtentTest getTest() {
        return test.get();
    }
}