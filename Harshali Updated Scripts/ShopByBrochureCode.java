package Selenium;

import java.util.regex.Pattern;
import java.util.concurrent.TimeUnit;
import org.testng.annotations.*;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.util.Assert;

import static org.testng.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import java.io.File;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.apache.commons.io.FileUtils;

public class ShopByBrochureCode {
    private WebDriver driver;
    private String baseUrl;
    private boolean acceptNextAlert = true;
    private StringBuffer verificationErrors = new StringBuffer();
    private JavascriptExecutor js;
    private ExtentReports extent;
    private ExtentSparkReporter sparkReporter;
    private ExtentTest test;

    @BeforeClass(alwaysRun = true)
    public void setUp() throws Exception {
        // Initialize ChromeDriver with incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        // Initialize ExtentReports for reporting
        extent = new ExtentReports();
        sparkReporter = new ExtentSparkReporter("ShopByBrochureCodeReport.html");
        extent.attachReporter(sparkReporter);
        test = extent.createTest("Shop By Brochure Code Test");
    }

    @Test
    public void testShopByBrochureCode() throws Exception {
        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.pass("Opened the website");

            try {
                driver.findElement(By.id("onetrust-accept-btn-handler")).click();
                test.pass("Clicked on Accept Cookies");
            } catch (Exception e) {
                test.fail("Failed to click on Accept Cookies: " + e.getMessage());
            }

            try {
                driver.findElement(By.xpath("//div[@id='m2-component']/label")).click();
                test.pass("Clicked on Terms and Conditions");
            } catch (Exception e) {
                test.fail("Failed to click on Terms and Conditions: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.id("zipcode-input")).click();
                driver.findElement(By.id("zipcode-input")).clear();
                driver.findElement(By.id("zipcode-input")).sendKeys("ba151rh");
                test.pass("Entered postcode 'ba151rh'");
            } catch (Exception e) {
                test.fail("Failed to enter postcode: " + e.getMessage());
            }

            try {
                driver.findElement(By.xpath("//input[@value='Check availability']")).click();
                test.pass("Clicked on 'Check availability'");
            } catch (Exception e) {
                test.fail("Failed to click on 'Check availability': " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.xpath("//input[@value='Confirm Postcode']")).click();
                test.pass("Clicked on 'Confirm Postcode'");
            } catch (Exception e) {
                test.fail("Failed to click on 'Confirm Postcode': " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.linkText("Shop by brochure code")).click();
                test.pass("Navigated to 'Shop by Brochure Code'");
            } catch (Exception e) {
                test.fail("Failed to navigate to 'Shop by Brochure Code': " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.name("items[0][sku]")).click();
                driver.findElement(By.name("items[0][sku]")).clear();
                driver.findElement(By.name("items[0][sku]")).sendKeys("111");
                test.pass("Entered SKU '111' for item 0");
            } catch (Exception e) {
                test.fail("Failed to enter SKU '111' for item 0: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.name("items[0][qty]")).click();
                test.pass("Clicked on quantity for item 0");
            } catch (Exception e) {
                test.fail("Failed to click on quantity for item 0: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.name("items[1][sku]")).click();
                driver.findElement(By.name("items[1][sku]")).clear();
                driver.findElement(By.name("items[1][sku]")).sendKeys("257");
                test.pass("Entered SKU '257' for item 1");
            } catch (Exception e) {
                test.fail("Failed to enter SKU '257' for item 1: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.name("items[1][qty]")).click();
                test.pass("Clicked on quantity for item 1");
            } catch (Exception e) {
                test.fail("Failed to click on quantity for item 1: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.name("items[2][sku]")).click();
                driver.findElement(By.name("items[2][sku]")).clear();
                driver.findElement(By.name("items[2][sku]")).sendKeys("322");
                test.pass("Entered SKU '322' for item 2");
            } catch (Exception e) {
                test.fail("Failed to enter SKU '322' for item 2: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.name("items[2][qty]")).click();
                test.pass("Clicked on quantity for item 2");
            } catch (Exception e) {
                test.fail("Failed to click on quantity for item 2: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.xpath("//form[@id='submit_form']/div/div[2]/div[3]/div")).click();
                test.pass("Clicked on the 'Submit' button for the form");
            } catch (Exception e) {
                test.fail("Failed to click on the 'Submit' button for the form: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.name("items[3][sku]")).click();
                driver.findElement(By.name("items[3][sku]")).clear();
                driver.findElement(By.name("items[3][sku]")).sendKeys("1110");
                test.pass("Entered SKU '1110' for item 3");
            } catch (Exception e) {
                test.fail("Failed to enter SKU '1110' for item 3: " + e.getMessage());
            }

            try {
                driver.findElement(By.name("items[3][qty]")).click();
                test.pass("Clicked on quantity for item 3");
            } catch (Exception e) {
                test.fail("Failed to click on quantity for item 3: " + e.getMessage());
            }

            try {Thread.sleep(3000);
                driver.findElement(By.xpath("//button[@id='submit']")).click();
                test.pass("Clicked on the submit button for item 3");
            } catch (Exception e) {
                test.fail("Failed to click on the submit button for item 3: " + e.getMessage());
            }

           
            try {Thread.sleep(2000);
            driver.findElement(By.xpath("//a[@class='action showcart cart-for-web']//*[name()='svg']//*[name()='path' and contains(@fill,'#796E67')]")).click();
                test.pass("Clicked on 'minicart'");
            } catch (Exception e) {
                test.fail("Failed to click on 'minicart': " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.linkText("View Basket")).click();
                test.pass("Navigated to the Basket");
            } catch (Exception e) {
                test.fail("Failed to navigate to the Basket: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.get("https://mcstaging.wiltshirefarmfoods.com/checkout/cart/");
                test.pass("Navigated to the Cart page");
            } catch (Exception e) {
                test.fail("Failed to navigate to the Cart page: " + e.getMessage());
            }

            //try {Thread.sleep(3000);
                //driver.findElement(By.xpath("//div[@class='loading-mask']")).click();
                //test.pass("Clicked on the plus button to add quantity");
           // } catch (Exception e) {
                //test.fail("Failed to click on the plus button: " + e.getMessage());
            //}

            try {Thread.sleep(2000);
                driver.findElement(By.linkText("Delete Card")).click();
                test.pass("Clicked on 'Delete Card'");
            } catch (Exception e) {
                test.fail("Failed to click on 'Delete Card': " + e.getMessage());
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
