package com.framework.stepDefinations;

import com.framework.base.DriverFactory;
import com.framework.pages.LoginPage;
import com.framework.utils.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSteps{
    @When("I login with all users from Excel")
    public void i_login_with_all_users_from_excel() {
        if (loginPage == null) {
            loginPage = new LoginPage(driver);
        }
        // Read login data from Excel
        java.util.List<String[]> loginData = com.framework.utils.ExcelDataReader.getLoginData("src/test/resources/data/loginData.xlsx");
        for (String[] row : loginData) {
            String username = row[0];
            String password = row[1];
            loginPage.login(username, password);
            // Optionally, add assertions or logging here
        }
    }

    private WebDriver driver = DriverFactory.getDriver();
    private LoginPage loginPage;

    @Given("I open the login page")
    public void i_open_the_login_page() {
        // Ensure config is loaded (Hooks usually does this, but safe to call)
        ConfigReader.loadConfig();

        String baseUrl = ConfigReader.getProperty("baseUrl");
        if (baseUrl == null || baseUrl.isEmpty()) {
            throw new RuntimeException("baseUrl is not set in config.properties");
        }

        driver.get(baseUrl);
        loginPage = new LoginPage(driver);
    }

    @When("I login with {string} and {string}")
    public void i_login_with_and(String username, String password) {
        if (loginPage == null) {
            loginPage = new LoginPage(driver);
        }
        loginPage.login(username, password);
    }

    @Then("I should see the dashboard")
    public void i_should_see_the_dashboard() {
        // Wait for URL or title to indicate dashboard; adapt as needed for your app
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean urlHasDashboard = false;
        try {
            urlHasDashboard = wait.until(d -> d.getCurrentUrl().toLowerCase().contains("dashboard"));
        } catch (Exception ignored) {
        }

        if (!urlHasDashboard) {
            // fallback to title contains check
            try {
                String title = driver.getTitle();
                Assert.assertTrue("Expected page title to contain 'Dashboard' but was: " + title,
                        title != null && title.toLowerCase().contains("dashboard"));
            } catch (AssertionError e) {
                // Re-throw with helpful message
                throw new AssertionError("Could not verify dashboard page (URL/title).", e);
            }
        }
    }
}