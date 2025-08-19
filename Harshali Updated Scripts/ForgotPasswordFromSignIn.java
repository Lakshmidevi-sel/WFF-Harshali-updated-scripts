package Selenium;

import static org.testng.Assert.fail;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ForgotPasswordFromSignIn {
    private WebDriver driver;
    private String baseUrl;
    private ExtentReports extent;
    private ExtentTest test;

    @BeforeClass(alwaysRun = true)
    public void setUp() throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        
        extent = new ExtentReports();
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("Forgot Password From Sign In.html");
        extent.attachReporter(sparkReporter);
    }

    @Test(priority = 1)
    public void testForgotPasswordFromSignIn() {
        test = extent.createTest("testForgotPasswordFromSignIn");

        // Step 1: Navigate to the website
        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.pass("Navigated to the site: https://mcstaging.wiltshirefarmfoods.com/");
        } catch (Exception e) {
            test.fail("Failed to navigate to the site: https://mcstaging.wiltshirefarmfoods.com/");
            Assert.fail();
        }

        // Step 2: Accept cookies if prompted
        try {
            driver.findElement(By.id("onetrust-accept-btn-handler")).click();
            test.pass("Clicked on Accept Cookies button");
        } catch (NoSuchElementException e) {
            test.pass("Cookie acceptance button not found. No action needed.");
        }

        // Step 3: Click on the Sign In link
        try {
            driver.findElement(By.linkText("Sign In")).click();
            test.pass("Clicked on Sign In link");
        } catch (Exception e) {
            test.fail("Failed to click on Sign In link");
            Assert.fail();
        }

        // Step 4: Click on the "Forgot your password?" link
        try {
            driver.findElement(By.linkText("Forgot your password?")).click();
            test.pass("Clicked on Forgot your password? link");
        } catch (Exception e) {
            test.fail("Failed to click on Forgot your password? link");
            Assert.fail();
        }

        // Step 5: Enter email address in the email input field
        WebElement emailField;
        try {
            emailField = driver.findElement(By.id("email_address"));
            emailField.clear();
            emailField.sendKeys("harshali.patil+1dec-stage@1digitals.com");
            test.pass("Entered email address");
        } catch (Exception e) {
            test.fail("Failed to enter email address");
            Assert.fail();
        }

        // Step 6: Click the submit button
        try {
            driver.findElement(By.xpath("//form[@id='form-validate']//button/span")).click();
            test.pass("Clicked submit button");
        } catch (Exception e) {
            test.fail("Failed to click submit button");
            Assert.fail();
        }
    }

    @Test(priority = 2)
    public void testMandatoryFieldValidation() {
        test = extent.createTest("testMandatoryFieldValidation");

        // Step 1: Navigate to the website
        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.pass("Navigated to the site: https://mcstaging.wiltshirefarmfoods.com/");
        } catch (Exception e) {
            test.fail("Failed to navigate to the site: https://mcstaging.wiltshirefarmfoods.com/");
            Assert.fail();
        }

        // Step 2: Click on the Sign In link
        try {
            driver.findElement(By.linkText("Sign In")).click();
            test.pass("Clicked on Sign In link");
        } catch (Exception e) {
            test.fail("Failed to click on Sign In link");
            Assert.fail();
        }

        // Step 3: Click on the "Forgot your password?" link
        try {
            driver.findElement(By.linkText("Forgot your password?")).click();
            test.pass("Clicked on Forgot your password? link");
        } catch (Exception e) {
            test.fail("Failed to click on Forgot your password? link");
            Assert.fail();
        }

        // Step 4: Click the submit button without entering email
        try {
            driver.findElement(By.xpath("//form[@id='form-validate']//button/span")).click();
            test.pass("Clicked submit button without entering email");
        } catch (Exception e) {
            test.fail("Failed to click submit button");
            Assert.fail();
        }
        
        // Step 5: Validate error message for the mandatory field
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorElement;
        try {
            errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email_address-error")));
            Assert.assertTrue(errorElement.isDisplayed(), "Error message for mandatory field is not displayed.");
            test.pass("Error message for mandatory field is displayed");
        } catch (Exception e) {
            test.fail("Error message for mandatory field is not displayed");
            Assert.fail();
        }
    }

    @Test(priority = 3)
    public void testEmailIdValidation() {
        test = extent.createTest("testEmailIdValidation");

        // Step 1: Navigate to the website
        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.pass("Navigated to the site: https://mcstaging.wiltshirefarmfoods.com/");
        } catch (Exception e) {
            test.fail("Failed to navigate to the site: https://mcstaging.wiltshirefarmfoods.com/");
            Assert.fail();
        }

        // Step 2: Click on the Sign In link
        try {
            driver.findElement(By.linkText("Sign In")).click();
            test.pass("Clicked on Sign In link");
        } catch (Exception e) {
            test.fail("Failed to click on Sign In link");
            Assert.fail();
        }

        // Step 3: Click on the "Forgot your password?" link
        try {
            driver.findElement(By.linkText("Forgot your password?")).click();
            test.pass("Clicked on Forgot your password? link");
        } catch (Exception e) {
            test.fail("Failed to click on Forgot your password? link");
            Assert.fail();
        }
        
        // Step 4: Enter invalid email address
        WebElement emailField;
        try {
            emailField = driver.findElement(By.id("email_address"));
            emailField.clear();
            emailField.sendKeys("harshali.patil+1dec-stage@1digitals"); // Invalid email format
            test.pass("Entered invalid email address");
        } catch (Exception e) {
            test.fail("Failed to enter email address");
            Assert.fail();
        }

        // Step 5: Click the submit button
        try {
            driver.findElement(By.xpath("//form[@id='form-validate']//button/span")).click();
            test.pass("Clicked submit button with invalid email");
        } catch (Exception e) {
            test.fail("Failed to click submit button");
            Assert.fail();
        }

        // Step 6: Validate error message for invalid email format
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorElement;
        try {
            errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email_address-error")));
            Assert.assertTrue(errorElement.isDisplayed(), "Error message for invalid email is not displayed.");
            test.pass("Error message for invalid email is displayed");
        } catch (Exception e) {
            test.fail("Error message for invalid email is not displayed");
            Assert.fail();
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            test.pass("Browser closed successfully");
        } else {
            test.fail("Browser was not initialized");
        }

        extent.flush(); // Write the results to the report
    }
}
