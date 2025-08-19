
package Selenium;

import java.util.regex.Pattern;
import java.util.concurrent.TimeUnit;
import org.testng.Assert;
import org.testng.annotations.*;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.ExtentTest;
import static org.testng.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.FluentWait;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class RegisteredUserPlaceOrderWithSavedAddressAndSavedCard {
    private WebDriver driver;
    private String baseUrl;
    private boolean acceptNextAlert = true;
    private StringBuffer verificationErrors = new StringBuffer();
    private JavascriptExecutor js;
    private ExtentReports extent;
    private ExtentSparkReporter sparkReporter;
    
    // Create an ExtentTest object to log individual test results
    private ExtentTest test;

    @BeforeClass(alwaysRun = true)
    public void setUp() throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        extent = new ExtentReports();
        sparkReporter = new ExtentSparkReporter("Registered User Place Order By Card.html");
        extent.attachReporter(sparkReporter);
    }

    @Test
    public void testRegisteredUserPlaceOrderByCard() throws Exception {
        // Start the test in ExtentReports
        test = extent.createTest("testRegisteredUserPlaceOrderByCard");

        try {
            // Navigate to the website
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.info("Navigated to website");

            // Accept cookies
            driver.findElement(By.id("onetrust-accept-btn-handler")).click();
            test.pass("Accepted cookies successfully");

            // Click on Sign In link
            driver.findElement(By.linkText("Sign In")).click();
            test.pass("Clicked on Sign In link");

            // Enter email and password
            driver.findElement(By.id("email")).clear();
            driver.findElement(By.id("email")).sendKeys("harshali.patil+1dec-stage@1digitals.com");
            driver.findElement(By.name("login[password]")).clear();
            driver.findElement(By.name("login[password]")).sendKeys("Test@123");
            test.pass("Entered login credentials");

            // Click on Login button
            driver.findElement(By.xpath("//body[@id='html-body']/div[4]")).click();
            test.pass("Clicked on login button");

            driver.findElement(By.id("maincontent")).click();
            driver.findElement(By.xpath("//form[@id='login-form']/fieldset/div[6]/div/button")).click();
            Thread.sleep(2000);  // Adding wait for UI load
            
            test.info("Login form submitted and waiting for page load");

            // Navigate to category and select product
            driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div[2]/div/div[2]/div/nav/ul/li/a/p")).click();
            test.pass("Navigated to product categories");

            driver.findElement(By.xpath("//span[normalize-space()='Lamb']")).click();
            test.pass("Selected Lamb category");

            driver.findElement(By.xpath("//li[1]//div[1]//div[2]//div[1]//div[2]//form[1]//button[1]")).click();
            test.pass("Selected product from the category");
            Thread.sleep(3000);
            // Add to cart
            driver.findElement(By.xpath("//button[@class='action tocart primary -left undefined']//span[@class='amtheme-title'][normalize-space()='Add']")).click();
            test.pass("Product added to cart");

            // Proceed to cart
            //driver.findElement(By.xpath("//main[@id='maincontent']/div/div/div/div[2]")).click();
            driver.findElement(By.cssSelector("svg.h-cart-svg > path")).click();
            driver.findElement(By.linkText("View Basket")).click();
            test.pass("Navigated to view basket");

            // Proceed to checkout
            driver.findElement(By.id("second-procced-checkout-button")).click();
            driver.findElement(By.xpath("//div[@id='checkout-step-shipping']/div/div/div[2]/div/div[2]")).click();
            test.pass("Started checkout process");

            // Select payment method
            driver.findElement(By.xpath("//button[@id='2825306']")).click();
            test.pass("Selected payment method");

            driver.findElement(By.xpath("//button[@type='submit']")).click();
            test.pass("Submitted payment information");
            Thread.sleep(3000);
            // Select delivery slot
            driver.findElement(By.xpath("//form[@id='delivery-slot-form']/div[3]/div/div[4]/label")).click();
            test.pass("Selected delivery slot");
            Thread.sleep(3000);
            // Select saved card payment
            driver.findElement(By.xpath("//div[@class='stripe-dropdown-selection']")).click();
            driver.findElement(By.xpath("//li[@id='pm_1Qey1hFVlCEThc3OSAjY9VGv']")).click();
            test.pass("Selected saved card for payment");
            Thread.sleep(3000);
            // Place order
            driver.findElement(By.xpath("//button[@id='place-order-trigger']/span")).click();
              // Wait for confirmation
            test.pass("Order placed successfully");
            Thread.sleep(3000);
            // Verify order confirmation
            driver.findElement(By.xpath("//main[@id='maincontent']/div/div/div[3]/div/h4")).click();
            test.pass("Order confirmation page displayed");
            
         // Click on the "View Order Details" link
            driver.findElement(By.linkText("View Order Details")).click();
            test.pass("Clicked on 'View Order Details' link");

            // Navigate to the order details page
            driver.get("https://mcstaging.wiltshirefarmfoods.com/sales/order/view/order_id/8205029/");
            test.pass("Navigated to the order details page");

            // Click on the element with XPath for account navigation
            driver.findElement(By.xpath("//div[@id='account-nav']/ul/li[3]/a/strong")).click();
            test.pass("Clicked on the account navigation link");

            Thread.sleep(2000);

            // Navigate to the order history page
            driver.get("https://mcstaging.wiltshirefarmfoods.com/sales/order/history/");
            test.pass("Navigated to the order history page");

        } catch (Exception e) {
            test.fail("Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());  // Fail the test
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() throws Exception {
        driver.quit();
        // Flush the extent report after all tests are done
        extent.flush();
    }
}

