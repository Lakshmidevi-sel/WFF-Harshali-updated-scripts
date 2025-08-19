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

public class Registered_user_place_order_via_favorite_products {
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
        sparkReporter = new ExtentSparkReporter("Registered_user_place_order_via_favorite_products.html");
        extent.attachReporter(sparkReporter);
    }
    
    @Test
    public void testRegisteredUserPlaceOrderViaFavoriteProducts() throws Exception {
        test = extent.createTest("Registered User Place Order Via Favorite Products");

        try {
            // Navigate to website
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.pass("Navigated to website");
            
            // If navigation fails
            if (!driver.getCurrentUrl().contains("wiltshirefarmfoods")) {
                test.fail("Failed to navigate to the website");
            }

            // Accept cookies
            driver.findElement(By.id("onetrust-accept-btn-handler")).click();
            test.pass("Cookies accepted");
            
            // If accepting cookies fails
            if (driver.findElement(By.id("onetrust-accept-btn-handler")).isDisplayed()) {
                test.fail("Cookies were not accepted successfully");
            }

            // Sign in
            driver.findElement(By.linkText("Sign In")).click();
            test.pass("Clicked Sign In link");
            Thread.sleep(2000);
            driver.findElement(By.id("maincontent")).click();
            driver.findElement(By.id("email")).clear();
            driver.findElement(By.id("email")).sendKeys("harshali.patil+25feb@1digitals.com");
            test.pass("Entered email address");
            Thread.sleep(2000);
            driver.findElement(By.id("maincontent")).click();
            driver.findElement(By.name("login[password]")).clear();
            driver.findElement(By.name("login[password]")).sendKeys("Test@123");
            test.pass("Entered password");
            Thread.sleep(2000);
            driver.findElement(By.xpath("//form[@id='login-form']/fieldset/div[6]/div/button")).click();
            test.pass("Clicked Sign In button");

            // Check if login was successful
            if (!driver.getCurrentUrl().contains("my-account")) {
                test.fail("Login failed: Incorrect credentials or page did not load");
            }

            // Navigate to favorites section
              driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
            //driver.findElement(By.cssSelector("svg.amtheme-icon.-hover-bg > use")).click();
            driver.findElement(By.xpath("//ul[@class='header-links']//a[normalize-space()='My Favourites']")).click();
            test.pass("Navigated to favorites section");

            // Add all products to cart
            Thread.sleep(5000);
            driver.findElement(By.xpath("//button[@id='addAllButton']/span")).click();
            test.pass("Added all favorite products to cart");

            // If the add to cart button doesn't work
            
            if (!driver.findElement(By.xpath("//button[@id='addAllButton']/span")).isEnabled()) {
                test.fail("Failed to add products to cart");
            }
            Thread.sleep(3000);
            // Go to the shopping cart
            driver.findElement(By.xpath("//a[@class='action showcart cart-for-web']//*[name()='svg']//*[name()='path' and contains(@fill,'#796E67')]")).click();
            driver.findElement(By.linkText("View Basket")).click();
            test.pass("Navigated to shopping cart");
            Thread.sleep(2000);
            // Proceed to checkout
            driver.findElement(By.id("second-procced-checkout-button")).click();
            test.pass("Clicked Proceed to Checkout");
            Thread.sleep(2000);
            // If checkout doesn't proceed
            if (!driver.findElement(By.id("second-procced-checkout-button")).isEnabled()) {
                test.fail("Failed to proceed to checkout");
            }
            Thread.sleep(2000);
            // Select shipping address
            //driver.findElement(By.xpath("//select[@id='shipping_address_id']")).click();
            //new Select(driver.findElement(By.id("shipping_address_id"))).selectByVisibleText("3rd address");
            driver.findElement(By.xpath("//div[@id='checkout-step-shipping']/div/div/div[2]/div/div[2]")).click();
            test.pass("Started checkout process");

            // Select payment method
            driver.findElement(By.xpath("/html[1]/body[1]/div[4]/main[1]/div[2]/div[1]/div[2]/div[2]/ol[1]/li[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[2]/button[1]")).click();
            test.pass("Selected payment method");
            
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            test.pass("Selected shipping address");

            // If shipping address selection fails
            //if (driver.findElement(By.id("shipping_address_id")).getText().equals("Select an address")) {
                //test.fail("Failed to select shipping address");
            //}

            // Select delivery slot
            driver.findElement(By.xpath("///form[@id='delivery-slot-form']/div[3]/div/div[4]/label")).click();
            test.pass("Selected delivery slot");

            // Select saved card payment
            driver.findElement(By.xpath("//div[@class='stripe-dropdown-selection']")).click();
            driver.findElement(By.xpath("//li[@id='pm_1Qey1hFVlCEThc3OSAjY9VGv']")).click();
            test.pass("Selected saved card for payment");

            

            // Place the order
            driver.findElement(By.xpath("//button[@id='place-order-trigger']/span")).click();
            test.pass("Clicked Place Order");

            // If placing order fails
            if (!driver.findElement(By.xpath("//button[@id='place-order-trigger']/span")).isEnabled()) {
                test.fail("Failed to place the order");
            }

            // Navigate back to homepage after placing the order
            driver.findElement(By.xpath("//main[@id='maincontent']/div/div/div[2]/div/div/div[2]/a")).click();
            driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div[2]/div/div[2]/div/nav/ul/li[2]/a/p/span")).click();
            test.pass("Navigated back to homepage after order");

        } catch (Exception e) {
            test.fail("Test failed due to exception: " + e.getMessage());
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
