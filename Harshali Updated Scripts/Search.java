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

public class Search {
    private WebDriver driver;
    private String baseUrl;
    private boolean acceptNextAlert = true;
    private StringBuffer verificationErrors = new StringBuffer();
    private JavascriptExecutor js;

    // Initialize ExtentReports and ExtentTest
    private ExtentReports extent;
    private ExtentSparkReporter sparkReporter;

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
        sparkReporter = new ExtentSparkReporter("Search.html");
        extent.attachReporter(sparkReporter);
    }

    @Test
    public void testSearch() throws Exception {
        // Initialize ExtentTest for the test case
        ExtentTest test = extent.createTest("testSearch");

        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.pass("Navigated to WFF homepage");
        } catch (Exception e) {
            test.fail("Failed to navigate to WFF homepage: " + e.getMessage());
        }

        try {
            driver.findElement(By.id("onetrust-accept-btn-handler")).click();
            test.pass("Clicked on the Accept Cookies button");
        } catch (Exception e) {
            test.fail("Failed to click on the Accept Cookies button: " + e.getMessage());
        }

        try {
            driver.findElement(By.xpath("//div[@id='m2-component']/label")).click();
            test.pass("Clicked on the label for an option");
        } catch (Exception e) {
            test.fail("Failed to click on the label for an option: " + e.getMessage());
        }

        try {
            driver.findElement(By.id("zipcode-input")).click();
            driver.findElement(By.id("zipcode-input")).clear();
            driver.findElement(By.id("zipcode-input")).sendKeys("ba151rh");
            test.pass("Entered postcode ba151rh");
        } catch (Exception e) {
            test.fail("Failed to enter postcode ba151rh: " + e.getMessage());
        }

        try {Thread.sleep(2000);
            driver.findElement(By.xpath("//input[@value='Check availability']")).click();
            test.pass("Clicked Check availability button");
        } catch (Exception e) {
            test.fail("Failed to click Check availability button: " + e.getMessage());
        }

        try {
            driver.findElement(By.xpath("//input[@value='Confirm Postcode']")).click();
            test.pass("Clicked Confirm Postcode button");
        } catch (Exception e) {
            test.fail("Failed to click Confirm Postcode button: " + e.getMessage());
        }

        try {Thread.sleep(2000);
            driver.findElement(By.id("search")).click();
            driver.findElement(By.id("search")).clear();
            driver.findElement(By.id("search")).sendKeys("veg");
            test.pass("Entered search term 'veg'");
        } catch (Exception e) {
            test.fail("Failed to enter search term 'veg': " + e.getMessage());
        }

        try {Thread.sleep(2000);
            driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='View Menu Packs'])[1]/following::*[name()='svg'][2]")).click();
            test.pass("Clicked on search result");
        } catch (Exception e) {
            test.fail("Failed to click on search result: " + e.getMessage());
        }

        try {Thread.sleep(2000);
            driver.findElement(By.id("search")).clear();
            driver.findElement(By.id("search")).sendKeys("111");
            test.pass("Entered search term '111'");
        } catch (Exception e) {
            test.fail("Failed to enter search term '111': " + e.getMessage());
        }

        try {
            driver.findElement(By.xpath("//button[@id='search-add-button-750']/span/span")).click();
            test.pass("Clicked the 'search-add-button'");
        } catch (Exception e) {
            test.fail("Failed to click the 'search-add-button': " + e.getMessage());
        }

        try {Thread.sleep(2000);
            driver.findElement(By.id("search")).click();
            driver.findElement(By.id("search")).click();
            driver.findElement(By.id("search")).clear();
            driver.findElement(By.id("search")).sendKeys("1110");
            test.pass("Entered search term '1110'");
        } catch (Exception e) {
            test.fail("Failed to enter search term '1110': " + e.getMessage());
        }

        try {Thread.sleep(2000);
            driver.findElement(By.xpath("//form[@id='search_mini_form']/div[2]/button")).click();
            test.pass("Clicked the search button");
        } catch (Exception e) {
            test.fail("Failed to click the search button: " + e.getMessage());
        }

        try {Thread.sleep(2000);
            driver.findElement(By.xpath("//div[@id='amasty-shopby-product-list']/div[2]/ol/li/div/div[2]/div/div[2]/form/button/span")).click();
            test.pass("Clicked 'add to cart' button");
        } catch (Exception e) {
            test.fail("Failed to click 'add to cart' button: " + e.getMessage());
        }

        try {Thread.sleep(2000);
            driver.findElement(By.id("search")).click();
            driver.findElement(By.id("search")).click();
            driver.findElement(By.id("search")).clear();
            driver.findElement(By.id("search")).sendKeys("257");
            test.pass("Entered search term '257'");
        } catch (Exception e) {
            test.fail("Failed to enter search term '257': " + e.getMessage());
        }

        try {Thread.sleep(2000);
            driver.findElement(By.linkText("Chicken Breast")).click();
            test.pass("Clicked on Chicken Breast product");
        } catch (Exception e) {
            test.fail("Failed to click on Chicken Breast product: " + e.getMessage());
        }

        try {Thread.sleep(4000);
            driver.findElement(By.xpath("//button[@id='product-addtocart-button']/span")).click();
            test.pass("Added Chicken Breast to cart");
        } catch (Exception e) {
            test.fail("Failed to add Chicken Breast to cart: " + e.getMessage());
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            ExtentTest test = extent.createTest("tearDown");
            test.pass("Browser closed successfully");
        } else {
            ExtentTest test = extent.createTest("tearDown");
            test.fail("Browser was not initialized");
        }

        extent.flush(); // Write the results to the report
    }
}
