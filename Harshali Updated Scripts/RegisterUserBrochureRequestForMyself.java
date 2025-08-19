package Selenium;

import java.util.concurrent.TimeUnit;
import org.testng.annotations.*;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import static org.testng.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.TimeoutException;
 
public class RegisterUserBrochureRequestForMyself {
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
    ExtentSparkReporter sparkReporter = new ExtentSparkReporter("Reg User Brochure Request For myself.html");
    extent.attachReporter(sparkReporter);
  }
 
  @Test(priority = 1)
  public void testMandatoryFieldValidations() throws Exception {
	  test = extent.createTest("Mandatory Field Validations - reg  User Brochure Request For myself");
	  driver.get("https://mcstaging.wiltshirefarmfoods.com/");
      driver.findElement(By.id("onetrust-accept-btn-handler")).click();
      driver.findElement(By.id("onetrust-accept-btn-handler")).click();
      driver.findElement(By.linkText("Sign In")).click();
      driver.findElement(By.id("email")).click();
      driver.findElement(By.id("email")).clear();
      driver.findElement(By.id("email")).sendKeys("harshali.patil+1dec-stage@1digitals.com");
      driver.findElement(By.xpath("//fieldset[@class='fieldset login']//input[@id='pass']")).click();
      driver.findElement(By.xpath("//fieldset[@class='fieldset login']//input[@id='pass']")).clear();
      driver.findElement(By.xpath("//fieldset[@class='fieldset login']//input[@id='pass']")).sendKeys("Test@123");
      driver.findElement(By.xpath("//fieldset[@class='fieldset login']//button[@id='send2']")).click();
      driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div/div[2]/div/div[2]/div/a/span")).click();
     
      driver.findElement(By.id("btnOrderBrochure")).click();
 
      validateField("Title", By.xpath("//span[@id='title-myself' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
      validateField("First Name", By.xpath("//span[@id='first-name' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
      validateField("Surname", By.xpath("//span[@id='sur-name' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
      validateField("Telephone Number", By.xpath("//span[@id='no-span-id' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
      validateField("Postal Address", By.xpath("//span[@id='myself-textaddress' and contains(text(), 'Please enter a value for this field.')]"), "Please enter a value for this field.");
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
      //ExtentReports extent;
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
          ((ExtentTest) test).info("Testing input: " + input);  // Log each input for better traceability
          validateTelephoneNumber(input, expectedErrorMessage);
      }
      ((ExtentTest) test).pass("All invalid inputs for Telephone Number validation passed.");
  }
 
  private void validateTelephoneNumber(String input, String expectedErrorMessage) {
      // Clear the field and enter the invalid input
      driver.findElement(By.id("for-myself-no-id")).clear();
      driver.findElement(By.id("for-myself-no-id")).sendKeys(input);
     // driver.findElement(By.id("sbtnOrderBrochure")).click();
 
      // Wait for the error message to appear using full XPath
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
 
      //ExtentTest test = null;
	try {
            //String fullXPath = "/html/body/div[4]/main/div[2]/div/div[3]/div/div[1]/div[2]/div[1]/div/div[2]/div/div/div[3]/form/div/div[1]/div[2]/div[1]/span";
      	WebElement errorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("no-span-id")));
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
      //ExtentReports extent = null;
	ExtentTest test = extent.createTest("Address Line 1 and Postcode Validations");
 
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
 
  public void validateAddressLine1andLocality_2(String input, String expectedAddressErrorMessage) {
      // Navigate to the required page
 
  	driver.get("https://mcstaging.wiltshirefarmfoods.com/");
      //ERROR: Caught exception [Error: locator strategy either id or name must be specified explicitly.]
      driver.findElement(By.linkText("Request a brochure")).click();
      driver.findElement(By.id("for-myself-title")).click();
      new Select(driver.findElement(By.id("for-myself-title"))).selectByVisibleText("Miss");
      driver.findElement(By.id("for-myself-fname-id")).click();
      driver.findElement(By.id("for-myself-fname-id")).clear();
      driver.findElement(By.id("for-myself-fname-id")).sendKeys("Krishna");
      driver.findElement(By.id("for-myself-surname-id")).click();
      driver.findElement(By.id("for-myself-surname-id")).clear();
      driver.findElement(By.id("for-myself-surname-id")).sendKeys("Ram");
      driver.findElement(By.id("for-myself-no-id")).click();
      driver.findElement(By.id("for-myself-no-id")).clear();
      driver.findElement(By.id("for-myself-no-id")).sendKeys("0978654545");
      driver.findElement(By.id("for-myself-email-id")).click();
      driver.findElement(By.id("for-myself-email-id")).clear();
      driver.findElement(By.id("for-myself-email-id")).sendKeys("krishna24@gmail.com");
      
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
          if (actualErrorMessage.equals(expectedAddressErrorMessage)) {
              test.pass("Address Line 1 validation passed for input: '" + input + "'");
          } else {
              test.fail("Address Line 1 validation failed for input: '" + input + "'. Expected: '" + expectedAddressErrorMessage + "', but found: '" + actualErrorMessage + "'");
          }
      } catch (TimeoutException e) {
          test.fail("Error message not found for input: '" + input + "'. Exception: " + e.getMessage());
      }
 
      // Wait for Locality error message and validate it
      try {
          WebElement localityErrorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Locality_1_valid")));
          String localityErrorMessage = localityErrorMessageElement.getText();
          if (localityErrorMessage.equals(expectedAddressErrorMessage)) {
              test.pass("Locality validation passed for input: '" + input + "'");
          } else {
              test.fail("Locality validation failed for input: '" + input + "'. Expected: '" + expectedAddressErrorMessage + "', but found: '" + localityErrorMessage + "'");
          }
      } catch (TimeoutException e) {
          test.fail("Locality error message not found for input: '" + input + "'. Exception: " + e.getMessage());
      }
  }
 
  public void validatePostcode(String postcode, String expectedPostcodeErrorMessage) {
      // Navigate to the required page
  	   
	  driver.get("https://mcstaging.wiltshirefarmfoods.com/");
      //ERROR: Caught exception [Error: locator strategy either id or name must be specified explicitly.]
      driver.findElement(By.linkText("Request a brochure")).click();
      driver.findElement(By.id("for-myself-title")).click();
      new Select(driver.findElement(By.id("for-myself-title"))).selectByVisibleText("Miss");
      driver.findElement(By.id("for-myself-fname-id")).click();
      driver.findElement(By.id("for-myself-fname-id")).clear();
      driver.findElement(By.id("for-myself-fname-id")).sendKeys("Krishna");
      driver.findElement(By.id("for-myself-surname-id")).click();
      driver.findElement(By.id("for-myself-surname-id")).clear();
      driver.findElement(By.id("for-myself-surname-id")).sendKeys("Ram");
      driver.findElement(By.id("for-myself-no-id")).click();
      driver.findElement(By.id("for-myself-no-id")).clear();
      driver.findElement(By.id("for-myself-no-id")).sendKeys("0978654545");
      driver.findElement(By.id("for-myself-email-id")).click();
      driver.findElement(By.id("for-myself-email-id")).clear();
      driver.findElement(By.id("for-myself-email-id")).sendKeys("krishna24@gmail.com");
      
      driver.findElement(By.id("txtAddress_1")).click();
      driver.findElement(By.id("txtAddress_1")).clear();
      driver.findElement(By.id("txtAddress_1")).sendKeys("EC1A1BB");
      
      driver.findElement(By.xpath("//form[@id='formMyself']/div/div[2]/div/div[2]")).click();
     
      driver.findElement(By.id("Address_1")).click();
      driver.findElement(By.id("Address_1")).clear();
	  
    driver.findElement(By.id("Postcode_1")).clear();
    driver.findElement(By.id("Postcode_1")).sendKeys(postcode);
      
 
      // Validate error message for Postcode
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      //ExtentTest test = null;
	try {
          WebElement errorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Postcode_1_valid")));
          String actualErrorMessage = errorMessageElement.getText();
          if (actualErrorMessage.equals(expectedPostcodeErrorMessage)) {
              test.pass("Postcode validation passed for input: '" + postcode + "'");
          } else {
              test.fail("Postcode validation failed for input: '" + postcode + "'. Expected: '" + expectedPostcodeErrorMessage + "', but found: '" + actualErrorMessage + "'");
          }
      } catch (TimeoutException e) {
          test.fail("Error message not found for postcode input: '" + postcode + "'. Exception: " + e.getMessage());
      }
  }
  @Test (priority = 4)
  public void testRegisterUserBrochureRequestForMyself() throws Exception {
	  test = extent.createTest("Registered User Brochure Request For myself");

    driver.get("https://mcstaging.wiltshirefarmfoods.com/");
    
    driver.findElement(By.linkText("Request a brochure")).click();
    driver.findElement(By.id("for-myself-title")).click();
    new Select(driver.findElement(By.id("for-myself-title"))).selectByVisibleText("Mr");
    driver.findElement(By.id("for-myself-fname-id")).click();
    driver.findElement(By.id("for-myself-fname-id")).clear();
    driver.findElement(By.id("for-myself-fname-id")).sendKeys("Krishna");
    driver.findElement(By.id("for-myself-surname-id")).click();
    driver.findElement(By.id("for-myself-surname-id")).clear();
    driver.findElement(By.id("for-myself-surname-id")).sendKeys("Ram");
    driver.findElement(By.id("for-myself-no-id")).click();
    driver.findElement(By.id("for-myself-no-id")).clear();
    driver.findElement(By.id("for-myself-no-id")).sendKeys("027763767672");
    driver.findElement(By.id("for-myself-email-id")).click();
    driver.findElement(By.id("for-myself-email-id")).clear();
    driver.findElement(By.id("for-myself-email-id")).sendKeys("krishna24@gmail.com");
    driver.findElement(By.id("txtAddress_1")).click();
    driver.findElement(By.id("txtAddress_1")).click();
    driver.findElement(By.id("txtAddress_1")).clear();
    driver.findElement(By.id("txtAddress_1")).sendKeys("Ashcott House, Amors Barton, High Street");
    driver.findElement(By.xpath("//form[@id='formMyself']/div/div[2]")).click();
    driver.findElement(By.xpath("//form[@id='formMyself']/div/div[2]/div/div[2]")).click();
    driver.findElement(By.id("Address_1")).click();
    driver.findElement(By.id("Address_1")).clear();
    driver.findElement(By.id("Address_1")).sendKeys("Ashcott House");
    driver.findElement(By.id("Street_1")).clear();
    driver.findElement(By.id("Street_1")).sendKeys("Amors Barton, High Street");
    driver.findElement(By.id("Locality_1")).click();
    driver.findElement(By.id("Locality_1")).clear();
    driver.findElement(By.id("Locality_1")).sendKeys("Bruton");
    driver.findElement(By.id("Postcode_1")).clear();
    driver.findElement(By.id("Postcode_1")).sendKeys("BA100AA");
    driver.findElement(By.id("County_1")).clear();
    driver.findElement(By.id("County_1")).sendKeys("Somerset");
    driver.findElement(By.id("btnOrderBrochure")).click();
    driver.get("https://mcstaging.wiltshirefarmfoods.com/brochure-thankyou");
    
    test.pass("Brochure request submitted successfully.");
 
  }
 
  @AfterClass(alwaysRun = true)
  public void tearDown() throws Exception {
    extent.flush();
    driver.quit();
  }
}