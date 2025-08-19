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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GuestUserPlaceOrderWithDifferentBillingAddress {
    private WebDriver driver;
    private String baseUrl;
    private boolean acceptNextAlert = true;
    private StringBuffer verificationErrors = new StringBuffer();
    private JavascriptExecutor js;

    // Initialize ExtentReports and ExtentTest
    private ExtentReports extent;
    private ExtentSparkReporter sparkReporter;
    private ExtentTest test;

    @BeforeClass(alwaysRun = true)
    public void setUp() throws Exception {
        // Set up WebDriver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        // Set up ExtentReports
        extent = new ExtentReports();
        sparkReporter = new ExtentSparkReporter("GuestUserPlaceOrderwithDifferentBillingAddress.html");
        extent.attachReporter(sparkReporter);
    }

    @Test
    public void testGuestUserPlaceOrderWithDifferentBillingAddress() throws Exception {
        test = extent.createTest("Guest User Place Order with Different Billing Address");

        // Step 1: Open website and accept cookies
        driver.get("https://mcstaging.wiltshirefarmfoods.com/");
        try {
            driver.findElement(By.id("onetrust-accept-btn-handler")).click();
            test.pass("Successfully clicked on accept cookies button");
        } catch (Exception e) {
            test.fail("Failed to click on accept cookies button: " + e.getMessage());
        }

        // Step 2: Search for items
        try {Thread.sleep(2000);
            driver.findElement(By.id("search")).click();
            driver.findElement(By.id("search")).clear();
            driver.findElement(By.id("search")).sendKeys("111");
            Thread.sleep(2000);
            driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Enter your delivery postcode'])[1]/following::*[name()='svg'][1]")).click();
            test.pass("Search and select items successfully");
        } catch (Exception e) {
            test.fail("Failed during search or selection: " + e.getMessage());
        }

        // Step 3: Add items to cart
        try {Thread.sleep(2000);
            driver.findElement(By.xpath("//button[@id='search-add-button-750']/span/span")).click();
            Thread.sleep(2000);
            driver.findElement(By.xpath("//button[@id='search-add-button-846']/span/span")).click();
            Thread.sleep(2000);
            driver.findElement(By.xpath("//button[@id='search-add-button-1306']/span/span")).click();
            test.pass("Items added to cart successfully");
        } catch (Exception e) {
            test.fail("Failed to add items to cart: " + e.getMessage());
        }
     // Step 4: Proceed to checkout
        try {
            driver.findElement(By.id("top-cart-btn-checkout")).click();
            test.pass("Clicked on checkout button successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on checkout button: " + e.getMessage());
        }

        try {
            driver.findElement(By.xpath("//div[@id='checkout']/div[2]")).click();
            test.pass("Clicked on the second div in the checkout section successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on the second div in the checkout section: " + e.getMessage());
        }

        // Step 5: Enter customer details
        try {Thread.sleep(2000);
            driver.findElement(By.id("customer-email")).clear();
            driver.findElement(By.id("customer-email")).sendKeys("avniboss123@gmail.com");
            Thread.sleep(2000);
            driver.findElement(By.xpath("//button[@id='first-continue']/span/span")).click();
            Thread.sleep(3000);
            test.pass("Proceed to checkout successfully");
        } catch (Exception e) {
            test.fail("Failed to enter customer details: " + e.getMessage());
        }

        // Step 6: Enter shipping address
        try {Thread.sleep(2000);
            driver.findElement(By.id("shipping_custom_attributes[title]")).click();
            new Select(driver.findElement(By.id("shipping_custom_attributes[title]"))).selectByVisibleText("Miss");
            test.pass("Shipping title 'Miss' selected successfully");
        } catch (Exception e) {
            test.fail("Failed to select shipping title 'Miss': " + e.getMessage());
        }
        try {Thread.sleep(2000);
        test.info("Filling shipping information");
            driver.findElement(By.id("shipping_firstname")).clear();
            driver.findElement(By.id("shipping_firstname")).sendKeys("Avni");
            driver.findElement(By.id("shipping_lastname")).clear();
            driver.findElement(By.id("shipping_lastname")).sendKeys("Boss");
            driver.findElement(By.xpath("//form[@id='search-postcode-form']//span[contains(text(),'Enter address manually')]")).click();
            driver.findElement(By.id("shipping_street[0]")).clear();
            driver.findElement(By.id("shipping_street[0]")).sendKeys("29 Elmfield");
            driver.findElement(By.id("shipping_street[1]")).clear();
            driver.findElement(By.id("shipping_street[1]")).sendKeys("Bradford-on-Avon");
            driver.findElement(By.id("shipping_city")).clear();
            driver.findElement(By.id("shipping_city")).sendKeys("Bradford-on-Avon");
            driver.findElement(By.id("shipping_postcode")).clear();
            driver.findElement(By.id("shipping_postcode")).sendKeys("BA15 1RH");
            driver.findElement(By.id("shipping_telephone")).clear();
            driver.findElement(By.id("shipping_telephone")).sendKeys("6756774557");
            test.pass("Shipping address entered successfully");
        } catch (Exception e) {
            test.fail("Failed to enter shipping address: " + e.getMessage());
        }

        // Step 7: Enter billing address
        try {driver.findElement(By.xpath("//label[@for='differentbillingaddress']")).click();
        	Thread.sleep(2000);
            driver.findElement(By.id("billing_title")).click();
            new Select(driver.findElement(By.id("billing_title"))).selectByVisibleText("Mrs");
            test.pass("Billing title 'Mrs' selected successfully");
        } catch (Exception e) {
            test.fail("Failed to select billing title 'Mrs': " + e.getMessage());
        }
        try {Thread.sleep(2000);
        test.info("Filling billing information");
            driver.findElement(By.id("billing_firstname")).clear();
            driver.findElement(By.id("billing_firstname")).sendKeys("Shreya");
            driver.findElement(By.id("billing_lastname")).clear();
            driver.findElement(By.id("billing_lastname")).sendKeys("Rao");
            driver.findElement(By.xpath("//form[@id='dsearch-postcode-form']//span[contains(text(),'Enter address manually')]")).click();
            driver.findElement(By.id("billing_street[0]")).clear();
            driver.findElement(By.id("billing_street[0]")).sendKeys("30A Eastover");
            driver.findElement(By.id("billing_city")).clear();
            driver.findElement(By.id("billing_city")).sendKeys("Bridgwater");
            driver.findElement(By.id("billing_postcode")).clear();
            driver.findElement(By.id("billing_postcode")).sendKeys("TA6 5AB");
            driver.findElement(By.id("billing_telephone")).clear();
            driver.findElement(By.id("billing_telephone")).sendKeys("9985647586");
            test.pass("Billing address entered successfully");
        } catch (Exception e) {
            test.fail("Failed to enter billing address: " + e.getMessage());
        }

        // Step 8: Select shipping method and continue
        try {
        	driver.findElement(By.xpath("//div[@id='shipping-method-buttons-container']/div/button/span")).click();
            driver.findElement(By.id("continue-checkout")).click();
            test.pass("Shipping method selected and checkout continued");
        } catch (Exception e) {
            test.fail("Failed to select shipping method or continue checkout: " + e.getMessage());
        }

        try {Thread.sleep(4000);
            driver.findElement(By.xpath("//span[@class='1']")).click();
            test.pass("Clicked on the delivery slot option successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on the delivery slot option: " + e.getMessage());
        }

        try {
            driver.findElement(By.id("block-discount-heading")).click();
            test.pass("Clicked on the discount heading successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on the discount heading: " + e.getMessage());
        }

        try {
            driver.findElement(By.id("discount-code")).click();
            test.pass("Clicked on the discount code field successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on the discount code field: " + e.getMessage());
        }

        try {
            driver.findElement(By.id("discount-code")).clear();
            test.pass("Cleared the discount code field successfully.");
        } catch (Exception e) {
            test.fail("Failed to clear the discount code field: " + e.getMessage());
        }

        try {
            driver.findElement(By.id("discount-code")).sendKeys("TEST123");
            test.pass("Entered discount code 'WFF123' successfully.");
        } catch (Exception e) {
            test.fail("Failed to enter discount code 'WFF123': " + e.getMessage());
        }

        try {Thread.sleep(2000);
            driver.findElement(By.xpath("//button[@value='Apply']")).click();
            test.pass("Clicked on the 'Apply' button successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on the 'Apply' button: " + e.getMessage());
        }

        try {Thread.sleep(4000);
        	driver.get("https://mcstaging.wiltshirefarmfoods.com/checkout/#payment");
        	 driver.findElement(By.xpath("//span[@data-bind=\"text: 'Cash, Cheque or Voucher'\"]")).click();
             Thread.sleep(3000);
             driver.findElement(By.xpath("//button[@id='place-order-trigger']//span[contains(text(),'Place Order')]")).click();
             Thread.sleep(2000);
             test.pass("Placed the order successfully using COD");
        } catch (Exception e) {
            test.fail("Failed to click on the check-mo option: " + e.getMessage());
        }

        try {
            driver.findElement(By.xpath("//button[@id='place-order-trigger']/span")).click();
            test.pass("Clicked on the place order button successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on the place order button: " + e.getMessage());
        }

        try {
            driver.findElement(By.xpath("//a[@id='view-order']")).click();
            test.pass("Clicked on the 'View Order' button successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on the 'View Order' button: " + e.getMessage());
        }

        try {
            driver.findElement(By.xpath("//main[@id='maincontent']/div[2]/div")).click();
            test.pass("Clicked on the main content area successfully.");
        } catch (Exception e) {
            test.fail("Failed to click on the main content area: " + e.getMessage());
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

        // Write the results to the report
        extent.flush();
    }
}
