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
 
public class RegisterUserBrochureRequestForSomeoneElse {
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
    ExtentSparkReporter sparkReporter = new ExtentSparkReporter("Registered User Brochure Request For Someone Else.html");
    extent.attachReporter(sparkReporter);
  }
 
  @Test(priority = 1)
  public void testMandatoryFieldValidations() throws Exception {
    test = extent.createTest("Mandatory Field Validations - Registered User Brochure Request For Someone Else");
    driver.get("https://mcstaging.wiltshirefarmfoods.com/");
    driver.findElement(By.id("onetrust-accept-btn-handler")).click();
    driver.findElement(By.linkText("Sign In")).click();
    driver.findElement(By.id("email")).clear();
    driver.findElement(By.id("email")).sendKeys("harshali.patil+1dec-stage@1digitals.com");
    driver.findElement(By.xpath("//fieldset[@class='fieldset login']//input[@id='pass']")).clear();
    driver.findElement(By.xpath("//fieldset[@class='fieldset login']//input[@id='pass']")).sendKeys("Test@123");
    driver.findElement(By.xpath("//fieldset[@class='fieldset login']//button[@id='send2']")).click();
    driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div/div[2]/div/div[2]/div/a/span")).click();
    driver.findElement(By.linkText("For someone else")).click();
 
    driver.findElement(By.id("sbtnOrderBrochure")).click();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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
    String expectedErrorMessage = "Please ensure this is a valid phone number.";
 
    for (String input : invalidInputs) {
      test.info("Testing input: " + input);
      validateTelephoneNumber(input, expectedErrorMessage);
    }
    test.pass("All invalid inputs for Telephone Number validation passed.");
  }
 
  private void validateTelephoneNumber(String input, String expectedErrorMessage) {
    driver.findElement(By.id("for-someone-no-id")).clear();
    driver.findElement(By.id("for-someone-no-id")).sendKeys(input);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    try {
      WebElement errorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("someone-no-span-id")));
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
    String[] invalidInputs = {
        "!@#$%", "Elmfield#House"
    };
    String[] invalidPostcodes = {
        "BA1", "BA15RHTXYZ"
    };
    String expectedAddressErrorMessage = "Special characters are not allowed in this field.";
    String expectedPostcodeErrorMessage = "Please enter a valid postcode.";
 
    for (String input : invalidInputs) {
      test.info("Testing invalid input for Address Line 1: " + input);
      validateAddressLine1andLocality(input, expectedAddressErrorMessage);
    }
 
    for (String postcode : invalidPostcodes) {
      test.info("Testing invalid input for Postcode: " + postcode);
      validatePostcode(postcode, expectedPostcodeErrorMessage);
    }
    test.pass("All invalid inputs for Address Line 1 and Postcode validations passed.");
  }
 
  private void validateAddressLine1andLocality(String input, String expectedErrorMessage) {
	  driver.get("https://mcstaging.wiltshirefarmfoods.com/");
	    driver.findElement(By.linkText("Request a brochure")).click();
	    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Request your Brochure'])[1]/following::h2[1]")).click();
	    driver.findElement(By.linkText("For someone else")).click();
	    driver.findElement(By.id("someone-their-title")).click();
	    new Select(driver.findElement(By.id("someone-their-title"))).selectByVisibleText("Mr");
	    driver.findElement(By.id("for-someone-fname-id")).click();
	    driver.findElement(By.id("for-someone-fname-id")).clear();
	    driver.findElement(By.id("for-someone-fname-id")).sendKeys("Rohan");
	    driver.findElement(By.id("for-someone-surname-id")).click();
	    driver.findElement(By.id("for-someone-surname-id")).clear();
	    driver.findElement(By.id("for-someone-surname-id")).sendKeys("Sharma");
	    driver.findElement(By.id("for-someone-no-id")).click();
	    driver.findElement(By.id("for-someone-no-id")).clear();
	    driver.findElement(By.id("for-someone-no-id")).sendKeys("0986562667");
	    driver.findElement(By.id("txtAddress_2")).click();
	    driver.findElement(By.id("txtAddress_2")).clear();
	    driver.findElement(By.id("txtAddress_2")).sendKeys("3 Elmfield");
	    driver.findElement(By.xpath("//form[@id='formSomeElse']/div/div[4]")).click();
	    driver.findElement(By.xpath("//form[@id='formSomeElse']/div/div[2]/div/div[2]")).click();
	    driver.findElement(By.id("Address_2")).click();
	    driver.findElement(By.id("Address_2")).clear();
	    driver.findElement(By.id("Address_2")).sendKeys("3 Elmfield");
 
    driver.findElement(By.id("Address_2")).clear();
    driver.findElement(By.id("Address_2")).sendKeys(input);
 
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
  }
 
  private void validatePostcode(String postcode, String expectedErrorMessage) {
//    driver.get("https://mcstaging.wiltshirefarmfoods.com/");
//    driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div/div[2]/div/div[2]/div/a/span")).click();
//    driver.findElement(By.linkText("For someone else")).click();
//    new Select(driver.findElement(By.id("someone-their-title"))).selectByVisibleText("Miss");
 
    driver.findElement(By.id("Postcode_2")).clear();
    driver.findElement(By.id("Postcode_2")).sendKeys(postcode);
 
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
  public void testRegisterUserBrochureRequestForSomeoneElse() throws Exception {
    test = extent.createTest("Register User Brochure Request For Someone Else");
    driver.get("https://mcstaging.wiltshirefarmfoods.com/");
    driver.findElement(By.linkText("Request a brochure")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Request your Brochure'])[1]/following::h2[1]")).click();
    driver.findElement(By.linkText("For someone else")).click();
    driver.findElement(By.id("someone-their-title")).click();
    new Select(driver.findElement(By.id("someone-their-title"))).selectByVisibleText("Mr");
    driver.findElement(By.id("for-someone-fname-id")).click();
    driver.findElement(By.id("for-someone-fname-id")).clear();
    driver.findElement(By.id("for-someone-fname-id")).sendKeys("Rohan");
    driver.findElement(By.id("for-someone-surname-id")).click();
    driver.findElement(By.id("for-someone-surname-id")).clear();
    driver.findElement(By.id("for-someone-surname-id")).sendKeys("Sharma");
    driver.findElement(By.id("for-someone-no-id")).click();
    driver.findElement(By.id("for-someone-no-id")).clear();
    driver.findElement(By.id("for-someone-no-id")).sendKeys("0986562667");
    driver.findElement(By.id("txtAddress_2")).click();
    driver.findElement(By.id("txtAddress_2")).clear();
    driver.findElement(By.id("txtAddress_2")).sendKeys("3 Elmfield");
    driver.findElement(By.xpath("//form[@id='formSomeElse']/div/div[4]")).click();
    driver.findElement(By.xpath("//form[@id='formSomeElse']/div/div[2]/div/div[2]")).click();
    driver.findElement(By.id("Address_2")).click();
    driver.findElement(By.id("Address_2")).clear();
    driver.findElement(By.id("Address_2")).sendKeys("3 Elmfield");
    driver.findElement(By.id("Locality_2")).click();
    driver.findElement(By.id("Locality_2")).clear();
    driver.findElement(By.id("Locality_2")).sendKeys("Bradford-on-Avon");
    driver.findElement(By.id("Postcode_2")).click();
    driver.findElement(By.id("Postcode_2")).clear();
    driver.findElement(By.id("Postcode_2")).sendKeys("BA151RH");
    driver.findElement(By.id("County_2")).click();
    driver.findElement(By.id("County_2")).clear();
    driver.findElement(By.id("County_2")).sendKeys("Wiltshire");
    driver.findElement(By.name("for-someone-else-your-relationship")).click();
    new Select(driver.findElement(By.name("for-someone-else-your-relationship"))).selectByVisibleText("Friend");
    driver.findElement(By.name("for-someone-else-your-how-did-you")).click();
    new Select(driver.findElement(By.name("for-someone-else-your-how-did-you"))).selectByVisibleText("TV");
    driver.findElement(By.id("sbtnOrderBrochure")).click();
    driver.get("https://mcstaging.wiltshirefarmfoods.com/brochure-thankyou");
 
  }
 
  @AfterClass(alwaysRun = true)
  public void tearDown() throws Exception {
    extent.flush();
    driver.quit();
  }
}