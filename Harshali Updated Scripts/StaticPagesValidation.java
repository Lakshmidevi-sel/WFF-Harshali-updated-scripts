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

public class StaticPagesValidation {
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
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("Static page validation.html");
        extent.attachReporter(sparkReporter);
    }
    
    @Test
    public void testStaticPages() throws Exception {
        test = extent.createTest("testStaticPages");

        try {
            // Navigate to URL
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.pass("Navigated to URL successfully");

            // Click on accept cookies button
            try {
                driver.findElement(By.id("onetrust-accept-btn-handler")).click();
                test.pass("Clicked on accept cookies button");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on accept cookies button: " + e.getMessage());
            }

            // Select checkbox for terms
            try {
                driver.findElement(By.xpath("//div[@id='m2-component']/label")).click();
                test.pass("Selected the checkbox for terms");
            } catch (NoSuchElementException e) {
                test.fail("Failed to select the checkbox for terms: " + e.getMessage());
            }

            // Enter the zipcode
            try {
                driver.findElement(By.id("zipcode-input")).click();
                driver.findElement(By.id("zipcode-input")).clear();
                driver.findElement(By.id("zipcode-input")).sendKeys("BA151RH");
                test.pass("Entered the zipcode");
            } catch (NoSuchElementException e) {
                test.fail("Failed to enter the zipcode: " + e.getMessage());
            }

            // Click on check availability button
            try {
                driver.findElement(By.xpath("//input[@value='Check availability']")).click();
                test.pass("Clicked on check availability button");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on check availability button: " + e.getMessage());
            }

            // Click on confirm postcode button
            try {
                driver.findElement(By.xpath("//input[@value='Confirm Postcode']")).click();
                test.pass("Clicked on confirm postcode button");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on confirm postcode button: " + e.getMessage());
            }

            // Click on menu item 1
            try {Thread.sleep(2000);
                driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div[2]/div/div[2]/div/nav/ul/li[3]/a/p/span")).click();
                test.pass("Clicked on menu item 1");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on menu item 1: " + e.getMessage());
            }

            // Click on menu item 2
            try {
                driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div[2]/div/div[2]/div/nav/ul/li[4]/a/p/span")).click();
                test.pass("Clicked on menu item 2");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on menu item 2: " + e.getMessage());
            }

            // Click on menu item 3
            try {
                driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div[2]/div/div[2]/div/nav/ul/li[5]/a/p/span")).click();
                test.pass("Clicked on menu item 3");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on menu item 3: " + e.getMessage());
            }

            // Click on Sitemap link
            try {
                driver.findElement(By.linkText("Sitemap")).click();
                test.pass("Clicked on Sitemap link");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on Sitemap link: " + e.getMessage());
            }

            // Click on Coronation Celebration link
            try {
                driver.findElement(By.linkText("CORONATION CELEBRATION")).click();
                test.pass("Clicked on Coronation Celebration link");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on Coronation Celebration link: " + e.getMessage());
            }

            // Click on add to basket button for item 1
            try {
                driver.findElement(By.xpath("//button[@id='basket-btn-788']/span")).click();
                test.pass("Clicked on add to basket button for item 1");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on add to basket button for item 1: " + e.getMessage());
            }

            // Click on add to basket button for item 2
            try {
                driver.findElement(By.xpath("//button[@id='basket-btn-1822']/span")).click();
                test.pass("Clicked on add to basket button for item 2");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on add to basket button for item 2: " + e.getMessage());
            }

            // Click on the SVG element following postcode error
            try {
                driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Unable to find Post-code.'])[1]/following::*[name()='svg'][2]")).click();
                test.pass("Clicked on the SVG element following postcode error");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on SVG element: " + e.getMessage());
            }

            // Click on delete item button for item 1
            try {Thread.sleep(2000);
                driver.findElement(By.id("del-btn-788")).click();
                test.pass("Clicked on delete item button for item 1");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on delete item button for item 1: " + e.getMessage());
            }

            // Click on main content area
            try {Thread.sleep(2000);
                driver.findElement(By.id("mp-list-items")).click();
                test.pass("Clicked on main content area");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on main content area: " + e.getMessage());
            }

            // Click on the 'Add to Wishlist' icon
            try {Thread.sleep(2000);
                driver.findElement(By.cssSelector("a.action.towishlist.amtheme-circle-icon > svg.amtheme-icon.-hover-bg > use")).click();
                test.pass("Clicked on add to wishlist icon");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on add to wishlist icon: " + e.getMessage());
            }

            // Navigate to login page
            driver.get("https://mcstaging.wiltshirefarmfoods.com//customer/account/login/referer/aHR0cHM6Ly9tY3N0YWdpbmcud2ZmcHJvLmNvLnVrL2Nvcm9uYXRpb24tY2VsZWJyYXRpb24%3D/");
            test.pass("Navigated to login page");

            // Enter email in login form
            driver.findElement(By.id("email")).click();
            driver.findElement(By.id("email")).clear();
            driver.findElement(By.id("email")).sendKeys("harshali.patil+1dec-stage@1digitals.com");
            driver.findElement(By.xpath("//fieldset[@class='fieldset login']//input[@id='pass']")).click();
            driver.findElement(By.xpath("//fieldset[@class='fieldset login']//input[@id='pass']")).clear();
            driver.findElement(By.xpath("//fieldset[@class='fieldset login']//input[@id='pass']")).sendKeys("Test@123");
            driver.findElement(By.xpath("//fieldset[@class='fieldset login']//button[@id='send2']")).click();
     
            // Navigate to Coronation Celebration page
            driver.get("https://mcstaging.wiltshirefarmfoods.com/coronation-celebration");
            test.pass("Navigated to Coronation Celebration page");

            // Click on item image
            try {
                driver.findElement(By.xpath("//img[@alt='Coronation Chicken with Bombay Potatoes ']")).click();
                test.pass("Clicked on Coronation Chicken image");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on Coronation Chicken image: " + e.getMessage());
            }

            // Navigate to product details page
            driver.get("https://mcstaging.wiltshirefarmfoods.com/coronation-chicken-with-bombay-potatoes");
            test.pass("Navigated to product details page");

            // Click on the product info area
            try {
                driver.findElement(By.xpath("//main[@id='maincontent']/div/div/div/div[2]")).click();
                test.pass("Clicked on the product info area");
            } catch (NoSuchElementException e) {
                test.fail("Failed to click on the product info area: " + e.getMessage());
            }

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

        extent.flush(); // Write the results to the report
    }
}
