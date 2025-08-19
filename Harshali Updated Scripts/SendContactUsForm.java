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

public class SendContactUsForm {
    private WebDriver driver;
    private String baseUrl;
    private boolean acceptNextAlert = true;
    private StringBuffer verificationErrors = new StringBuffer();
    private JavascriptExecutor js;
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
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("Contact Us form.html");
        extent.attachReporter(sparkReporter);
    }

    @Test(priority = 1)
    public void testMandatoryFieldValidation() throws Exception {
        test = extent.createTest("testMandatoryFieldValidation");

        try {
            // Navigate to the Contact Us page
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.info("Navigating to the home page");
            driver.findElement(By.id("onetrust-accept-btn-handler")).click();
            test.pass("Accepted cookies pop-up");

            driver.findElement(By.linkText("Contact Us")).click();
            test.pass("Clicked on 'Contact Us' link");

            driver.get("https://mcstaging.wiltshirefarmfoods.com/contact-us");
            test.pass("Navigated to 'Contact Us' page");

            // Click the submit button without filling out the form
            driver.findElement(By.xpath("//form[@id='contact-form']/div/div/button/span")).click();
            test.pass("Clicked submit button without filling out form");

            // Validate error messages for mandatory fields
            validateErrorMessage("name-error", "Name is required.");
            test.pass("Validated error message for 'Name'");

            validateErrorMessage("email-error", "Email is required.");
            test.pass("Validated error message for 'Email'");

            validateErrorMessage("postcode-error", "Postcode is required.");
            test.pass("Validated error message for 'Postcode'");

            validateErrorMessage("telephone-error", "Telephone is required.");
            test.pass("Validated error message for 'Telephone'");

            validateErrorMessage("contact-reason-error", "Contact reason is required.");
            test.pass("Validated error message for 'Contact reason'");

            validateErrorMessage("comment-error", "Comment is required.");
            test.pass("Validated error message for 'Comment'");
        } catch (Exception e) {
            test.fail("Test failed due to: " + e.getMessage());
            throw e; 
        }
    }

    private void validateErrorMessage(String errorId, String expectedMessage) {
        try {
            WebElement errorElement = driver.findElement(By.id(errorId));
            Assert.assertTrue(errorElement.isDisplayed(), expectedMessage + " not displayed.");
            Assert.assertEquals(errorElement.getText(), expectedMessage, "Error message mismatch for " + errorId);
        } catch (NoSuchElementException e) {
            test.fail("Error element for " + errorId + " not found.");
            Assert.fail("Error element for " + errorId + " not found.");
        }
    }

    @Test(priority = 2)
    public void testSendContactUsForm() throws Exception {
        test = extent.createTest("testSendContactUsForm");

        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.info("Navigating to the home page");
            
            driver.findElement(By.linkText("Contact Us")).click();
            test.pass("Clicked on 'Contact Us' link");

            driver.get("https://mcstaging.wiltshirefarmfoods.com/contact-us");
            test.pass("Navigated to 'Contact Us' page");

            driver.findElement(By.id("name")).click();
            test.pass("Clicked on Name field");

            driver.findElement(By.id("name")).clear();
            test.pass("Cleared Name field");

            driver.findElement(By.id("name")).sendKeys("Harshali Patil");
            test.pass("Entered Name 'Harshali Patil'");

            driver.findElement(By.xpath("//form[@id='contact-form']/fieldset")).click();
            test.pass("Clicked outside name field");

            driver.findElement(By.id("email")).click();
            driver.findElement(By.id("email")).clear();
            driver.findElement(By.id("email")).sendKeys("harshali.patil@1digitals.com");
            test.pass("Entered Email 'harshali.patil@1digitals.com'");

            driver.findElement(By.id("postcode")).click();
            driver.findElement(By.id("postcode")).clear();
            driver.findElement(By.id("postcode")).sendKeys("EC1A1BB");
            test.pass("Entered Postcode 'EC1A1BB'");

            driver.findElement(By.id("telephone")).click();
            driver.findElement(By.id("telephone")).clear();
            driver.findElement(By.id("telephone")).sendKeys("0987864543");
            test.pass("Entered Telephone '0987864543'");

            driver.findElement(By.id("contact-reason")).click();
            new Select(driver.findElement(By.id("contact-reason"))).selectByVisibleText("General feedback");
            test.pass("Selected 'General feedback' from Contact Reason dropdown");

            driver.findElement(By.id("comment")).click();
            driver.findElement(By.id("comment")).clear();
            driver.findElement(By.id("comment")).sendKeys("No comments");
            test.pass("Entered Comment 'No comments'");

            driver.findElement(By.xpath("//form[@id='contact-form']/div/div/button/span")).click();
            test.pass("Clicked on submit button after filling the form");

        } catch (Exception e) {
            test.fail("Test failed due to: " + e.getMessage());
            throw e;
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() throws Exception {
        driver.quit();
        String verificationErrorString = verificationErrors.toString();
        if (!"".equals(verificationErrorString)) {
            fail(verificationErrorString);
        }
        extent.flush();
    }

    private boolean isElementPresent(By by) {
        try {
            driver.findElement(by);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    private boolean isAlertPresent() {
        try {
            driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    private String closeAlertAndGetItsText() {
        try {
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            if (acceptNextAlert) {
                alert.accept();
            } else {
                alert.dismiss();
            }
            return alertText;
        } finally {
            acceptNextAlert = true;
        }
    }
}
