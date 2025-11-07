
package com.framework.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

/**
 * TestRunner for Cucumber BDD tests.
 *
 * To run a particular feature file, set the 'features' option to the file path.
 * To run only scenarios with a specific tag, set the 'tags' option.
 * You can also combine both for fine-grained control.
 *
 * Example Maven commands:
 * mvn test -Dcucumber.options="--tags @smoke"
 * mvn test -Dcucumber.options="src/test/resources/features/login.feature"
 * mvn test -Dcucumber.options="src/test/resources/features/login.feature --tags @positive"
 */
@RunWith(Cucumber.class)
@CucumberOptions(
    // Run all features in the folder
    features = "src/test/resources/features",
    // To run a specific feature file, change to e.g. "src/test/resources/features/login.feature"
    glue = {"com.framework.stepDefinations", "com.framework.hooks"},
    plugin = {"pretty", "html:target/cucumber-reports.html", "json:target/cucumber.json"},
    monochrome = true
    // Uncomment to run only scenarios with a tag:
    // tags = "@smoke"
    // Example: tags = "@positive"
)
public class TestRunner {
    // No code needed; configuration only
}
