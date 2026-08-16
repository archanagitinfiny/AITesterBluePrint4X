package com.enterprise.qa.tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.enterprise.qa.pages.LoginPage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ValidLoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    private static final String APP_URL = "https://login.salesforce.com/?locale=in";
    private static final String VALID_USERNAME = "your-username-here@example.com";
    private static final String VALID_PASSWORD = "your-password-here";

    @BeforeTest
    public void setUp() {
        try {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            driver = new ChromeDriver(options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage(APP_URL);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize the WebDriver session", e);
        }
    }

    @Test(priority = 1)
    public void verifyLoginPageElementsAreDisplayed() {
        try {
            Assert.assertTrue(loginPage.isUsernameFieldDisplayed(), "Username field should be visible");
            Assert.assertTrue(loginPage.isForgotPasswordLinkDisplayed(), "Forgot password link should be visible");
            Assert.assertEquals(loginPage.getPageTitle(), "Login | Salesforce",
                    "Page title should match the expected Salesforce login title");
        } catch (AssertionError e) {
            throw new AssertionError("UI elements verification failed on login page: " + e.getMessage(), e);
        }
    }

    @Test(priority = 2)
    public void verifyValidLoginNavigatesToHomePage() {
        try {
            loginPage.doLogin(VALID_USERNAME, VALID_PASSWORD);
            Assert.assertFalse(loginPage.isErrorDisplayed(),
                    "No error message should be displayed after a valid login attempt");
        } catch (Exception e) {
            throw new RuntimeException("Valid login flow failed: " + e.getMessage(), e);
        }
    }

    @AfterTest
    public void tearDown() {
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to close the WebDriver session cleanly", e);
        }
    }
}
