package com.example.automationtestingbasics.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class BaseTest {
    protected static ExtentReports extent;
    protected ExtentTest test;
    protected WebDriver driver;

    // Called from Cucumber Hooks before all tests
    public void setupExtent() {
        if (extent == null) {  // initialize only once
            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
    }

    // Called from Cucumber Hooks after all tests
    public void tearDownExtent() {
        if (extent != null) {
            extent.flush();
        }
    }

    // Called from Cucumber Hooks before each scenario
    public void setUpDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // Called from Cucumber Hooks after each scenario
    public void tearDownDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    // Optional getters for encapsulation
    public WebDriver getDriver() {
        return driver;
    }

    public ExtentReports getExtent() {
        return extent;
    }

    public ExtentTest getTest() {
        return test;
    }

    public void setTest(ExtentTest test) {
        this.test = test;
    }
}
