package com.framework.hooks;

import io.cucumber.java.Before;
import org.testng.annotations.*;
import com.framework.base.DriverFactory;
import com.framework.utils.ConfigReader;

/**
 * Hooks class demonstrating both Cucumber and TestNG lifecycle hooks.
 * Use Cucumber hooks for BDD scenarios and TestNG hooks for suite/class/method setup.
 */
/**
 * Hooks class demonstrating Cucumber and TestNG lifecycle hooks with practical examples.
 */
public class Hooks {
    // Cucumber hook: runs before each scenario (used for browser setup)
    @Before
    public void setUp() {
        ConfigReader.loadConfig();
        String browser = ConfigReader.getProperty("browser");
        DriverFactory.initDriver(browser);
        System.out.println("[Cucumber] Before Scenario: Browser initialized for " + browser);
    }

    // TestNG hook: runs once before the entire suite (e.g., DB connection)
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("[TestNG] Before Suite: Connect to DB or global resources");
        // Example: DBUtil.connect();
    }

    // TestNG hook: runs once after the entire suite (e.g., DB disconnect)
    @AfterSuite
    public void afterSuite() {
        System.out.println("[TestNG] After Suite: Disconnect from DB or global resources");
        // Example: DBUtil.disconnect();
    }

    // TestNG hook: runs before each <test> block in testng.xml (e.g., environment setup)
    @BeforeTest
    public void beforeTest() {
        System.out.println("[TestNG] Before Test: Set environment variables or config");
        // Example: EnvUtil.setEnv("QA");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("[TestNG] After Test: Clean up environment variables or config");
        // Example: EnvUtil.resetEnv();
    }

    // TestNG hook: runs once before each test class (e.g., initialize shared test data)
    @BeforeClass
    public void beforeClass() {
        System.out.println("[TestNG] Before Class: Initialize shared test data");
        // Example: TestData.init();
    }

    @AfterClass
    public void afterClass() {
        System.out.println("[TestNG] After Class: Clean up shared test data");
        // Example: TestData.cleanup();
    }

    // TestNG hook: runs before each test method (e.g., start logging)
    @BeforeMethod
    public void beforeMethod() {
        System.out.println("[TestNG] Before Method: Start logging for test");
        // Example: Logger.startTest();
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("[TestNG] After Method: Stop logging for test");
        // Example: Logger.stopTest();
    }

   
}
