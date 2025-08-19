package Selenium;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.*;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class GuestUserBrochureRequestForSomeoneElse {
    private WebDriver driver;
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

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("GuestUserBrochureRequestForSomeoneElse.html");
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        sparkReporter.config().setReportName("Brochure Request Test Report");
        sparkReporter.config().setDocumentTitle("Automation Report");
    }

    @Test(priority = 1)
    public void testMandatoryFieldValidations() throws Exception {
        test = extent.createTest("Mandatory Field Validations - Guest User Brochure Request For Someone Else");

        driver.get("https://mcstaging.wiltshirefarmfoods.com/");
        driver.findElement(By.id("onetrust-accept-btn-handler")).click();
        driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div/div[2]/div/div[2]/div/a/span")).click();
        driver.findElement(By.linkText("For someone else")).click();
     
        driver.findElement(By.id("sbtnOrderBrochure")).click();

        validateField("Their Surname", By.xpath("//span[@id='someone-sur-name' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
        validateField("Their Title", By.xpath("//span[@id='title-someone' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
        validateField("Their First Name", By.xpath("//span[@id='someone-first-name' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
        validateField("Their Telephone Number", By.xpath("//span[@id='someone-no-span-id' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
        validateField("Their Postal Address", By.xpath("//span[@id='someone-textaddress' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
    }

    private void validateField(String fieldName, By fieldLocator, String expectedErrorMessage) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(fieldLocator));

        if (errorMessageElement.getText().contains(expectedErrorMessage)) {
            test.pass(fieldName + " validation passed: " + errorMessageElement.getText());
        } else {
            test.fail(fieldName + " validation failed. Expected: " + expectedErrorMessage + ", but found: " + errorMessageElement.getText());
        }
    }
   
    @Test(priority = 2)
    public void testTelephoneNumberValidations() throws Exception {
        test = extent.createTest("Telephone Number Validations");

        // Define test cases
        String[] invalidInputs = {
            "123-456-7890", // Non-numeric characters
            "12345", // Too short
            "123456789012", // Too long
            "ABC1234567", // Non-numeric characters
            "12345!67890", // Invalid format with special characters
            "1111111111", // Sequential numbers (optional)
            "123456789" // Missing digit
        };

        // Expected error message
        String expectedErrorMessage = "Please ensure this is a valid phone number.";

        for (String input : invalidInputs) {
            test.info("Testing input: " + input);  // Log each input for better traceability
            validateTelephoneNumber(input, expectedErrorMessage);
        }
        test.pass("All invalid inputs for Telephone Number validation passed.");
    }

    private void validateTelephoneNumber(String input, String expectedErrorMessage) {
        // Clear the field and enter the invalid input
        driver.findElement(By.id("for-someone-no-id")).clear();
        driver.findElement(By.id("for-someone-no-id")).sendKeys(input);
       // driver.findElement(By.id("sbtnOrderBrochure")).click();

        // Wait for the error message to appear using full XPath
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

        try {
              //String fullXPath = "/html/body/div[4]/main/div[2]/div/div[3]/div/div[1]/div[2]/div[1]/div/div[2]/div/div/div[3]/form/div/div[1]/div[2]/div[1]/span";
        	WebElement errorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("someone-no-span-id")));
            String errorMessageText = errorMessageElement.getText();

            // Validate the error message
            if (errorMessageText.equals(expectedErrorMessage)) {
                test.pass("Telephone number validation passed for input: '" + input + "'");
            } else {
                test.fail("Telephone number validation failed for input: '" + input + "'. Expected: '" + expectedErrorMessage + "', but found: '" + errorMessageText + "'");
            }
        } catch (TimeoutException e) {
            test.fail("Error message not found for input: '" + input + "'. Exception: " + e.getMessage());
        }
    }
   
    @Test(priority = 3)
    public void testAddressLine1AndPostcodeValidations() throws Exception {
        test = extent.createTest("Address Line 1 and Postcode Validations");

        // Define invalid test cases for Address Line 1
        String[] invalidInputs = {
            "!@#$%", // Invalid characters
            "Elmfield#House" // Invalid character in between text
        };

        // Define invalid test cases for Postcode
        String[] invalidPostcodes = {
            "BA1",        // Too short
            "BA15RHTXYZ"  // Too long
        };

        // Expected error messages
        String expectedAddressErrorMessage = "Special characters are not allowed in this field.";
        String expectedPostcodeErrorMessage = "Please enter a valid postcode.";

        // Loop through all the invalid inputs and validate each for Address Line 1
        for (String input : invalidInputs) {
            test.info("Testing invalid input for Address Line 1: " + input);  // Log each input for clarity
            validateAddressLine1andLocality_2(input, expectedAddressErrorMessage);
        }

        // Loop through all the invalid postcodes and validate each
        for (String postcode : invalidPostcodes) {
            test.info("Testing invalid input for Postcode: " + postcode);  // Log each postcode for clarity
            validatePostcode(postcode, expectedPostcodeErrorMessage);
        }

        test.pass("All invalid inputs for Address Line 1 and Postcode validations passed.");
    }

    private void validateAddressLine1andLocality_2(String input, String expectedErrorMessage) {
        // Navigate to the required page
        driver.get("https://mcstaging.wiltshirefarmfoods.com/");
        driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div/div[2]/div/div[2]/div/a/span")).click();
        driver.findElement(By.linkText("For someone else")).click();

        // Fill in the form except for Address Line 1 and Locality
        driver.get("https://mcstaging.wiltshirefarmfoods.com/");
        driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div/div[2]/div/div[2]/div/a/span")).click();
        driver.findElement(By.linkText("For someone else")).click();

       
        new Select(driver.findElement(By.id("someone-their-title"))).selectByVisibleText("Miss");
      driver.findElement(By.id("for-someone-fname-id")).clear();
      driver.findElement(By.id("txtAddress_2")).clear();
      driver.findElement(By.xpath("//form[@id='formSomeElse']/div/div[4]")).click();
      driver.findElement(By.xpath("//form[@id='formSomeElse']/div/div[2]/div/div[2]")).click();
      driver.findElement(By.id("Address_2")).sendKeys("3 Elmfield");
      driver.findElement(By.id("Locality_2")).clear();
      driver.findElement(By.id("Locality_2")).sendKeys("Bradford-on-Avon");
      driver.findElement(By.id("Postcode_2")).clear();
      driver.findElement(By.id("Postcode_2")).sendKeys("BA151RH");
      driver.findElement(By.id("County_2")).clear();
      driver.findElement(By.id("County_2")).sendKeys("Wiltshire");
      new Select(driver.findElement(By.name("for-someone-else-your-relationship"))).selectByVisibleText("Friend");
       
      driver.findElement(By.id("txtAddress_2")).clear();
      driver.findElement(By.id("Address_2")).sendKeys(input);
      driver.findElement(By.id("Locality_2")).clear();
      driver.findElement(By.id("Locality_2")).sendKeys(input);

        // Submit the form (if needed)
        // driver.findElement(By.id("sbtnOrderBrochure")).click();

        // Validate error message for Address Line 1
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement errorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Address_2_valid")));
            String actualErrorMessage = errorMessageElement.getText();
            if (actualErrorMessage.equals(expectedErrorMessage)) {
                test.pass("Address Line 1 validation passed for input: '" + input + "'");
            } else {
                test.fail("Address Line 1 validation failed for input: '" + input + "'. Expected: '" + expectedErrorMessage + "', but found: '" + actualErrorMessage + "'");
            }
        } catch (TimeoutException e) {
            test.fail("Error message not found for input: '" + input + "'. Exception: " + e.getMessage());
        }

        // Wait for Locality error message and validate it
        try {
            WebElement localityErrorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Locality_2_valid")));
            String localityErrorMessage = localityErrorMessageElement.getText();
            if (localityErrorMessage.equals(expectedErrorMessage)) {
                test.pass("Locality validation passed for input: '" + input + "'");
            } else {
                test.fail("Locality validation failed for input: '" + input + "'. Expected: '" + expectedErrorMessage + "', but found: '" + localityErrorMessage + "'");
            }
        } catch (TimeoutException e) {
            test.fail("Locality error message not found for input: '" + input + "'. Exception: " + e.getMessage());
        }
    }

    private void validatePostcode(String postcode, String expectedErrorMessage) {
        // Navigate to the required page
    driver.get("https://mcstaging.wiltshirefarmfoods.com/");
        driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div/div[2]/div/div[2]/div/a/span")).click();
        driver.findElement(By.linkText("For someone else")).click();

       
        new Select(driver.findElement(By.id("someone-their-title"))).selectByVisibleText("Miss");
      driver.findElement(By.id("for-someone-fname-id")).clear();
      driver.findElement(By.id("txtAddress_2")).clear();
      driver.findElement(By.xpath("//form[@id='formSomeElse']/div/div[4]")).click();
      driver.findElement(By.xpath("//form[@id='formSomeElse']/div/div[2]/div/div[2]")).click();
      driver.findElement(By.id("Address_2")).sendKeys("3 Elmfield");
      driver.findElement(By.id("Locality_2")).clear();
      driver.findElement(By.id("Locality_2")).sendKeys("Bradford-on-Avon");
      driver.findElement(By.id("Postcode_2")).clear();
      driver.findElement(By.id("Postcode_2")).sendKeys("BA151RH");
      driver.findElement(By.id("County_2")).clear();
      driver.findElement(By.id("County_2")).sendKeys("Wiltshire");
      new Select(driver.findElement(By.name("for-someone-else-your-relationship"))).selectByVisibleText("Friend");
       
//      driver.findElement(By.id("txtAddress_2")).clear();
//      driver.findElement(By.id("Address_2")).sendKeys(input);
//      driver.findElement(By.id("Locality_2")).clear();
//      driver.findElement(By.id("Locality_2")).sendKeys(input);
      driver.findElement(By.id("Postcode_2")).clear();
      driver.findElement(By.id("Postcode_2")).sendKeys(postcode);
        //driver.findElement(By.id("sbtnOrderBrochure")).click();

        // Submit the form (if needed)
        // driver.findElement(By.id("sbtnOrderBrochure")).click();

        // Validate error message for Postcode
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement errorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Postcode_2_valid")));
            String actualErrorMessage = errorMessageElement.getText();
            if (actualErrorMessage.equals(expectedErrorMessage)) {
                test.pass("Postcode validation passed for input: '" + postcode + "'");
            } else {
                test.fail("Postcode validation failed for input: '" + postcode + "'. Expected: '" + expectedErrorMessage + "', but found: '" + actualErrorMessage + "'");
            }
        } catch (TimeoutException e) {
            test.fail("Error message not found for postcode input: '" + postcode + "'. Exception: " + e.getMessage());
        }
    }

    @Test(priority = 4)
    public void testGuestUserBrochureRequestForSomeoneElse() throws Exception {
        test = extent.createTest("Guest User Brochure Request For Someone Else");

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

            // Open the URL
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
           
            // Accept cookies
           // driver.findElement(By.id("onetrust-accept-btn-handler")).click();
           
            // Click on Brochure Request link
            driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div/div[2]/div/div[2]/div/a/span")).click();
           
            // Click on "For someone else"
            driver.findElement(By.linkText("For someone else")).click();

            // Fill in the details for someone else
            new Select(driver.findElement(By.id("someone-their-title"))).selectByVisibleText("Miss");
            driver.findElement(By.id("for-someone-fname-id")).clear();
            driver.findElement(By.id("for-someone-fname-id")).sendKeys("Neha");
            driver.findElement(By.id("for-someone-surname-id")).clear();
            driver.findElement(By.id("for-someone-surname-id")).sendKeys("Joshi");
            driver.findElement(By.id("for-someone-no-id")).clear();
            driver.findElement(By.id("for-someone-no-id")).sendKeys("06856475437");

            // Fill in the address
            driver.findElement(By.id("txtAddress_2")).click();
            driver.findElement(By.id("txtAddress_2")).clear();
            driver.findElement(By.id("txtAddress_2")).sendKeys("EC1A1BB");
           
            driver.findElement(By.xpath("//form[@id='formSomeElse']/div/div[4]")).click();
            driver.findElement(By.xpath("//form[@id='formSomeElse']/div/div[2]/div/div[2]")).click();
            driver.findElement(By.id("Address_2")).sendKeys("3 Elmfield");
    
            driver.findElement(By.id("Locality_2")).clear();
            driver.findElement(By.id("Locality_2")).sendKeys("Bradford-on-Avon");
            driver.findElement(By.id("Postcode_2")).clear();
            driver.findElement(By.id("Postcode_2")).sendKeys("BA151RH");
            driver.findElement(By.id("County_2")).clear();
            driver.findElement(By.id("County_2")).sendKeys("Wiltshire");
           
            // Select relationship
            new Select(driver.findElement(By.name("for-someone-else-your-relationship"))).selectByVisibleText("Friend");

            // Click on 'Submit' button
            driver.findElement(By.id("sbtnOrderBrochure")).click();

            // Wait until the "Thank you" message is visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Thank you for your request')]")));

            // Alternatively, wait until element with specific class and data attributes is visible
            // wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.dtn-Title[data-content-type='heading'][data-element='main']")));

            // If no exception, the test passes
            test.pass("Brochure request submitted successfully.");
  
    }
catch (Exception e) {
            // On failure, log the error and capture a screenshot
            test.fail("Test failed: " + e.getMessage());
            takeScreenshot("testGuestUserBrochureRequestForSomeoneElse_Failure");
        }
    }

    private void takeScreenshot(String testName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            String dest = "C:\\Users\\admin\\Pictures\\Saved Pictures\\" + testName + ".png";
            File destination = new File(dest);
            FileUtils.copyFile(source, destination);
            test.addScreenCaptureFromPath(dest);
        } catch (IOException e) {
            test.fail("Screenshot capture failed: " + e.getMessage());
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() throws Exception {
        driver.quit();
        extent.flush();
    }
}
