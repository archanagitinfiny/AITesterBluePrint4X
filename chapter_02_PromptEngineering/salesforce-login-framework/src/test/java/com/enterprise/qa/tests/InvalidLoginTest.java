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

public class InvalidLoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    private static final String APP_URL = "https://login.salesforce.com/?locale=in";
    private static final String INVALID_USERNAME = "invalid.user@example.com";
    private static final String INVALID_PASSWORD = "invalid-password-123";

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
    public void verifyInvalidCredentialsShowErrorMessage() {
        try {
            loginPage.doLogin(INVALID_USERNAME, INVALID_PASSWORD);
            Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be displayed for invalid credentials");
            Assert.assertTrue(loginPage.getErrorMessageText().contains("Please check your username and password"),
                    "Error message text should indicate invalid credentials");
        } catch (Exception e) {
            throw new RuntimeException("Invalid credentials test case failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 2)
    public void verifyBlankCredentialsShowErrorMessage() {
        try {
            loginPage.doLogin("", "");
            Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be displayed for blank credentials");
            Assert.assertTrue(loginPage.getErrorMessageText().contains("Please check your username and password"),
                    "Error message text should indicate blank credentials are not allowed");
        } catch (Exception e) {
            throw new RuntimeException("Blank credentials test case failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 3)
    public void verifyRememberMeCheckboxIsFunctional() {
        try {
            loginPage.enterUsername(INVALID_USERNAME);
            loginPage.enterPassword(INVALID_PASSWORD);
            loginPage.checkRememberMe();
            loginPage.clickLoginButton();
            Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should still be displayed after Remember Me selection");
        } catch (Exception e) {
            throw new RuntimeException("Remember Me functionality test case failed: " + e.getMessage(), e);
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
