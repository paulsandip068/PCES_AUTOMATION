package com.framework.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.framework.stepDefinations", "com.framework.hooks"},
    plugin = {"pretty", "html:target/cucumber-reports.html", "json:target/cucumber.json"},
    monochrome = true,
    // Run only smoke or regression scenarios
    tags = "@smoke or @regression"
    // Example: tags = "@smoke and not @wip" to exclude work-in-progress
    // Example: tags = "(@smoke or @regression) and @critical" for critical tests
)
public class TestNGCucumberRunner extends AbstractTestNGCucumberTests {
    // No code needed; TestNG will run Cucumber scenarios
}
