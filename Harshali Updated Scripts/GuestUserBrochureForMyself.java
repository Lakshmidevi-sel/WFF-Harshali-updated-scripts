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

public class GuestUserBrochureForMyself {
    private WebDriver driver;
    private ExtentReports extent;
    private ExtentTest test;

    @BeforeClass(alwaysRun = true)
    public void setUp() throws Exception {
        // Set ChromeOptions for incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        // Initialize ChromeDriver with options
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        // Initialize ExtentReports for test reporting
        extent = new ExtentReports();
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("Guest_User_Brochure_Request_For_Myself.html");
        extent.attachReporter(sparkReporter);
    }

    @Test(priority = 1)
    public void testMandatoryFieldValidations() {
        test = extent.createTest("Mandatory Field Validations - Guest User Brochure Request For Myself");

        driver.get("https://mcstaging.wiltshirefarmfoods.com/");
        driver.findElement(By.id("onetrust-accept-btn-handler")).click();
        driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div/div[2]/div/div[2]/div/a/span")).click();
        driver.findElement(By.id("btnOrderBrochure")).click();

        // Validate mandatory fields
        validateField("Their Surname", By.xpath("//span[@id='sur-name' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
        validateField("Their Title", By.xpath("//span[@id='title-myself' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
        validateField("Their First Name", By.xpath("//span[@id='first-name' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
        validateField("Their Telephone Number", By.xpath("//span[@id='no-span-id' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
        validateField("Their Postal Address", By.xpath("//span[@id='myself-textaddress' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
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
    public void testTelephoneNumberValidations() {
        test = extent.createTest("Telephone Number Validations");

        // Define invalid inputs
        String[] invalidInputs = {
            "123-456-7890", "12345", "123456789012", "ABC1234567", "12345!67890", "1111111111", "123456789"
        };

        // Expected error message
        String expectedErrorMessage = "Please ensure this is a valid phone number.";

        for (String input : invalidInputs) {
            test.info("Testing input: " + input);
            validateTelephoneNumber(input, expectedErrorMessage);
        }

        test.pass("All invalid inputs for Telephone Number validation passed.");
    }

    private void validateTelephoneNumber(String input, String expectedErrorMessage) {
        // Clear and input the invalid telephone number
        driver.findElement(By.id("for-myself-no-id")).clear();
        driver.findElement(By.id("for-myself-no-id")).sendKeys(input);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

        try {
            WebElement errorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("no-span-id")));
            String errorMessageText = errorMessageElement.getText();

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
        //ERROR: Caught exception [Error: locator strategy either id or name must be specified explicitly.]
        driver.findElement(By.linkText("Request a brochure")).click();
        driver.findElement(By.id("for-myself-title")).click();
        new Select(driver.findElement(By.id("for-myself-title"))).selectByVisibleText("Miss");
        driver.findElement(By.id("for-myself-fname-id")).click();
        driver.findElement(By.id("for-myself-fname-id")).clear();
        driver.findElement(By.id("for-myself-fname-id")).sendKeys("Richa");
        driver.findElement(By.id("for-myself-surname-id")).click();
        driver.findElement(By.id("for-myself-surname-id")).clear();
        driver.findElement(By.id("for-myself-surname-id")).sendKeys("Roy");
        driver.findElement(By.id("for-myself-no-id")).click();
        driver.findElement(By.id("for-myself-no-id")).clear();
        driver.findElement(By.id("for-myself-no-id")).sendKeys("0978654545");
        driver.findElement(By.id("for-myself-email-id")).click();
        driver.findElement(By.id("for-myself-email-id")).clear();
        driver.findElement(By.id("for-myself-email-id")).sendKeys("richa123@gmail.com");
        
        driver.findElement(By.id("txtAddress_1")).click();
        driver.findElement(By.id("txtAddress_1")).clear();
        driver.findElement(By.id("txtAddress_1")).sendKeys("EC1A1BB");
        
 
        driver.findElement(By.xpath("//form[@id='formMyself']/div/div[2]/div/div[2]")).click();
        
        
        driver.findElement(By.id("Address_1")).click();
        driver.findElement(By.id("Address_1")).clear();
        driver.findElement(By.id("Address_1")).sendKeys(input);
        driver.findElement(By.id("Locality_1")).click();
        driver.findElement(By.id("Locality_1")).clear();
        driver.findElement(By.id("Locality_1")).sendKeys(input);
       
 
        // Validate error message for Address Line 1
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement errorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Address_1_valid")));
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
            WebElement localityErrorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Locality_1_valid")));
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
        //ERROR: Caught exception [Error: locator strategy either id or name must be specified explicitly.]
        driver.findElement(By.linkText("Request a brochure")).click();
        driver.findElement(By.id("for-myself-title")).click();
        new Select(driver.findElement(By.id("for-myself-title"))).selectByVisibleText("Miss");
        driver.findElement(By.id("for-myself-fname-id")).click();
        driver.findElement(By.id("for-myself-fname-id")).clear();
        driver.findElement(By.id("for-myself-fname-id")).sendKeys("Richa");
        driver.findElement(By.id("for-myself-surname-id")).click();
        driver.findElement(By.id("for-myself-surname-id")).clear();
        driver.findElement(By.id("for-myself-surname-id")).sendKeys("Roy");
        driver.findElement(By.id("for-myself-no-id")).click();
        driver.findElement(By.id("for-myself-no-id")).clear();
        driver.findElement(By.id("for-myself-no-id")).sendKeys("0978654545");
        driver.findElement(By.id("for-myself-email-id")).click();
        driver.findElement(By.id("for-myself-email-id")).clear();
        driver.findElement(By.id("for-myself-email-id")).sendKeys("richa123@gmail.com");
        
        driver.findElement(By.id("txtAddress_1")).click();
        driver.findElement(By.id("txtAddress_1")).clear();
        driver.findElement(By.id("txtAddress_1")).sendKeys("EC1A1BB");
        
 
        driver.findElement(By.xpath("//form[@id='formMyself']/div/div[2]/div/div[2]")).click();
        
        
        driver.findElement(By.id("Address_1")).click();
        driver.findElement(By.id("Address_1")).clear();
        driver.findElement(By.id("Address_1")).sendKeys("3 Elmfield");
        driver.findElement(By.id("Locality_1")).click();
        driver.findElement(By.id("Locality_1")).clear();
        driver.findElement(By.id("Locality_1")).sendKeys("Bradford-on-Avon");
 
        
      driver.findElement(By.id("Postcode_1")).clear();
      driver.findElement(By.id("Postcode_1")).sendKeys(postcode);
        
 
        // Validate error message for Postcode
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement errorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Postcode_1_valid")));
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
        test = extent.createTest("Guest User Brochure Request For Myself");
 
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
 
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            //ERROR: Caught exception [Error: locator strategy either id or name must be specified explicitly.]
            driver.findElement(By.linkText("Request a brochure")).click();
            driver.findElement(By.id("for-myself-title")).click();
            new Select(driver.findElement(By.id("for-myself-title"))).selectByVisibleText("Miss");
            driver.findElement(By.id("for-myself-fname-id")).click();
            driver.findElement(By.id("for-myself-fname-id")).clear();
            driver.findElement(By.id("for-myself-fname-id")).sendKeys("Richa");
            driver.findElement(By.id("for-myself-surname-id")).click();
            driver.findElement(By.id("for-myself-surname-id")).clear();
            driver.findElement(By.id("for-myself-surname-id")).sendKeys("Roy");
            driver.findElement(By.id("for-myself-no-id")).click();
            driver.findElement(By.id("for-myself-no-id")).clear();
            driver.findElement(By.id("for-myself-no-id")).sendKeys("0978654545");
            driver.findElement(By.id("for-myself-email-id")).click();
            driver.findElement(By.id("for-myself-email-id")).clear();
            driver.findElement(By.id("for-myself-email-id")).sendKeys("richa123@gmail.com");
            driver.findElement(By.id("txtAddress_1")).click();
            driver.findElement(By.id("txtAddress_1")).clear();
            driver.findElement(By.id("txtAddress_1")).sendKeys("EC1A1BB");
            //driver.findElement(By.xpath("//main[@id='maincontent']/div[2]/div/div[2]/div/div/div[2]/div")).click();
            driver.findElement(By.xpath("//form[@id='formMyself']/div/div[2]/div/div[2]")).click();
            driver.findElement(By.id("Address_1")).click();
            driver.findElement(By.id("Address_1")).clear();
            driver.findElement(By.id("Address_1")).sendKeys("Mount Pleasant Mail Centre");
            driver.findElement(By.id("Locality_1")).click();
            driver.findElement(By.id("Locality_1")).clear();
            driver.findElement(By.id("Locality_1")).sendKeys("London");
            driver.findElement(By.id("Postcode_1")).click();
            driver.findElement(By.id("Postcode_1")).clear();
            driver.findElement(By.id("Postcode_1")).sendKeys("EC1A1BB");
            driver.findElement(By.id("County_1")).click();
            driver.findElement(By.id("County_1")).clear();
            driver.findElement(By.id("County_1")).sendKeys("United Kingdom");
            driver.findElement(By.id("btnOrderBrochure")).click();
            driver.findElement(By.xpath("//main[@id='maincontent']/div[2]/div/div[3]/div/div/div[2]")).click();
 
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
 
    private void takeScreenshot(String testName) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		String dest = "C:\\Users\\admin\\Pictures\\Saved Pictures\\" + testName + ".png";
		File destination = new File(dest);
		FileUtils.copyFile(source, destination);
		test.addScreenCaptureFromPath(dest);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() throws Exception {
        driver.quit();
        extent.flush();
    }
}
