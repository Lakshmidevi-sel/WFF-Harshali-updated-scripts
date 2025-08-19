package Selenium;

import java.util.regex.Pattern;
import java.util.concurrent.TimeUnit;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.ExtentTest;

import static org.testng.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import org.apache.commons.io.FileUtils;

public class GuestUserPlaceOrderByCOD {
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
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("Guest User Place Order By COD.html");
        extent.attachReporter(sparkReporter);
    }

    @Test
    public void testGuestUserPlaceOrderByCOD() throws Exception {
        test = extent.createTest("testGuestUserPlaceOrderByCOD");

        // Step 1: Navigate to website
        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.pass("Navigated to the website successfully");
        } catch (Exception e) {
            test.fail("Failed to navigate to the website: " + e.getMessage());
        }

        // Step 2: Accept cookies
        try {
            driver.findElement(By.id("onetrust-accept-btn-handler")).click();
            test.pass("Accepted cookies successfully");
        } catch (Exception e) {
            test.fail("Failed to accept cookies: " + e.getMessage());
        }

        // Step 3: Select Delivery Option
        try {
            driver.findElement(By.xpath("//div[@id='m2-component']/label")).click();
            test.pass("Selected Delivery Option successfully");
        } catch (Exception e) {
            test.fail("Failed to select Delivery Option: " + e.getMessage());
        }

        // Step 4: Input ZIP Code
        try {
            driver.findElement(By.id("zipcode-input")).click();
            driver.findElement(By.id("zipcode-input")).clear();
            driver.findElement(By.id("zipcode-input")).sendKeys("ba151rh");
            driver.findElement(By.xpath("//input[@value='Check availability']")).click();
            driver.findElement(By.xpath("//input[@value='Confirm Postcode']")).click();
            test.pass("Entered ZIP code and confirmed availability successfully");
        } catch (Exception e) {
            test.fail("Failed to enter ZIP code and confirm availability: " + e.getMessage());
        }

        try {
            // Use WebDriverWait to ensure the search box is visible and clickable
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
          Thread.sleep(2000);
            WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='search']")));
          Thread.sleep(2000);

            searchBox.clear();  // Clear any existing text in the search box
            searchBox.sendKeys("veg");  // Enter the search term "veg"
            Thread.sleep(2000);
            //searchBox.submit();  // Submit the search form (or alternatively click the search button)
            
            test.pass("Searched for products successfully");
        } catch (Exception e) {
            test.fail("Failed to search for products: " + e.getMessage());
        }

        // Step 6: Select Products
        try {
            // Assuming the products are clickable elements after the search
            WebElement firstProduct = driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Please enter a number from 1-999'])[1]/following::span[2]"));
            firstProduct.click();  // Click on the first product
            Thread.sleep(2000);
            WebElement secondProduct = driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Please enter a number from 1-999'])[3]/following::span[2]"));
            secondProduct.click();  // Click on the second product
            test.pass("Selected products successfully");
        } catch (Exception e) {
            test.fail("Failed to select products: " + e.getMessage());
        }

        // Step 7: View Basket
        try {
            // Open the basket using the cart icon
            WebElement cartIcon = driver.findElement(By.cssSelector("svg.h-cart-svg > path"));
            cartIcon.click();  // Click on the cart icon to open the basket
            
            // Optionally, click on the "View Basket" link to see the basket details
            driver.findElement(By.linkText("View Basket")).click();
            test.pass("Viewed basket successfully");
        } catch (Exception e) {
            test.fail("Failed to view basket: " + e.getMessage());
        }

        // Step 8: Proceed to Checkout
        try {
            driver.findElement(By.xpath("//form[@id='form-validate']/div/div/div/button")).click();
            driver.findElement(By.xpath("//body[@id='html-body']/div[4]")).click();
            driver.findElement(By.id("customer-email")).clear();
            driver.findElement(By.id("customer-email")).sendKeys("harshali.patil+11@1digitals.com");
            Thread.sleep(2000);
            driver.findElement(By.xpath("//button[@id='first-continue']/span/span")).click();
            Thread.sleep(3000);
            test.pass("Proceed to checkout successfully");
        } catch (Exception e) {
            test.fail("Failed to proceed to checkout: " + e.getMessage());
        }

        // Step 9: Add Shipping Information
        try {
        	driver.findElement(By.id("shipping_firstname")).click();
            driver.findElement(By.id("shipping_firstname")).clear();
            driver.findElement(By.id("shipping_firstname")).sendKeys("Riya");
            driver.findElement(By.id("shipping_lastname")).click();
            driver.findElement(By.id("shipping_lastname")).clear();
            driver.findElement(By.id("shipping_lastname")).sendKeys("Rao");
            driver.findElement(By.xpath("//div[@id='enter-address']/span/u/span")).click();
            driver.findElement(By.id("shipping_street[0]")).click();
            driver.findElement(By.id("shipping_street[0]")).clear();
            driver.findElement(By.id("shipping_street[0]")).sendKeys("3 Elmfield");
            driver.findElement(By.id("shipping_city")).click();
            driver.findElement(By.id("shipping_city")).clear();
            driver.findElement(By.id("shipping_city")).sendKeys("Bradford-on-Avon"); 
            driver.findElement(By.id("shipping_postcode")).click();
            driver.findElement(By.id("shipping_postcode")).clear();
            driver.findElement(By.id("shipping_postcode")).sendKeys("BA151RH");
            driver.findElement(By.id("shipping_telephone")).click();
            driver.findElement(By.id("shipping_telephone")).clear();
            driver.findElement(By.id("shipping_telephone")).sendKeys("9786756473");
            driver.findElement(By.id("delivery-notes")).click();
            driver.findElement(By.id("delivery-notes")).clear();
            driver.findElement(By.id("delivery-notes")).sendKeys("drop on the door");
            driver.findElement(By.xpath("//div[@id='shipping-method-buttons-container']/div/button/span")).click();
            Thread.sleep(3000);
            test.pass("Shipping information added successfully");
        } catch (Exception e) {
            test.fail("Failed to add shipping information: " + e.getMessage());
        }

        // Step 10: Select Payment Method and Place Order
        try {
        	driver.findElement(By.xpath("//span[@class='1']")).click();
            Thread.sleep(2000);
            driver.findElement(By.xpath("//span[@class='1']")).click();
            Thread.sleep(2000);
            driver.get("https://mcstaging.wiltshirefarmfoods.com/checkout/#payment");
            
            driver.findElement(By.xpath("//span[@data-bind=\"text: 'Cash, Cheque or Voucher'\"]")).click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//button[@id='place-order-trigger']//span[contains(text(),'Place Order')]")).click();
            Thread.sleep(3000);
            test.pass("Placed the order successfully using COD");
        } catch (Exception e) {
            test.fail("Failed to place the order using COD: " + e.getMessage());
        }
        try {
            driver.findElement(By.xpath("//a[@id='pin-order-popup']")).click();
            test.pass("Clicked on the 'Pin my orders' button successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on the 'pin-order-popup' button: " + e.getMessage());
        }

        try {
            driver.findElement(By.id("nickname")).click();
            test.pass("Clicked on the nickname field successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on the nickname field: " + e.getMessage());
        }

        try {
            driver.findElement(By.id("nickname")).clear();
            test.pass("Cleared the nickname field successfully.");
        } catch (Exception e) {
            test.fail("Failed to clear the nickname field: " + e.getMessage());
        }

        try {
            driver.findElement(By.id("nickname")).sendKeys("Test order");
            test.pass("Entered 'Test order' into the nickname field successfully.");
        } catch (Exception e) {
            test.fail("Failed to enter 'Test order' into the nickname field: " + e.getMessage());
        }

        try {
            driver.findElement(By.id("pin-order-guest")).click();
            test.pass("Clicked on the 'pin-order-guest' button successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on the 'pin-order-guest' button: " + e.getMessage());
        }

        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/register");
            test.pass("Navigated to the registration page successfully.");
        } catch (Exception e) {
            test.fail("Failed to navigate to the registration page: " + e.getMessage());
        }


    

}

    @AfterClass(alwaysRun = true)
    public void tearDown() throws Exception {
      extent.flush();
      driver.quit();
    } }