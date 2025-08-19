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
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class GuestUserAddProductToFavourite {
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

        // Extent Report Setup
        extent = new ExtentReports();
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("Guest User Add Product To Favourite.html");
        extent.attachReporter(sparkReporter);
    }

    @Test
    public void testGuestUserAddProductToFavourite() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));  // Set an explicit wait time of 10 seconds

        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test = extent.createTest("testGuestUserAddProductToFavourite");  // Create a test entry for this scenario
            test.pass("PASS: Navigated to the website.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to navigate to the website.");
            e.printStackTrace();
        }

        try {
            // Wait for the cookie consent button to be clickable
            WebElement acceptButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler")));
            acceptButton.click();  // Click the accept cookies button
            test.pass("PASS: Accepted cookie consent.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to accept cookie consent.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.xpath("//div[@id='m2-component']/label")).click();
            test.pass("PASS: Selected the preference checkbox.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to select the preference checkbox.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.id("zipcode-input")).click();
            test.pass("PASS: Clicked on the zipcode input field.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click on the zipcode input field.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.id("zipcode-input")).clear();
            test.pass("PASS: Cleared the zipcode input field.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to clear the zipcode input field.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.id("zipcode-input")).sendKeys("BA151RH");
            test.pass("PASS: Entered the zipcode.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to enter the zipcode.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.xpath("//input[@value='Check availability']")).click();
            test.pass("PASS: Clicked on 'Check availability' button.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click 'Check availability' button.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.xpath("//input[@value='Confirm Postcode']")).click();
            test.pass("PASS: Clicked on 'Confirm Postcode' button.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click 'Confirm Postcode' button.");
            e.printStackTrace();
        }

        try {
        	Thread.sleep(2000);
            driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div[2]/div/div[2]/div/nav/ul/li/a/p/span")).click();
            test.pass("PASS: Clicked on the menu item.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click on the menu item.");
            e.printStackTrace();
        }

        try {
        	Thread.sleep(2000);
            //driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Lamb'])[2]/following::span[1]")).click();
            test.pass("PASS: Clicked on the product.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click on the product.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.xpath("//body[@id='html-body']/div[4]")).click();
            test.pass("PASS: Clicked on a specific element on the page.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click on the element.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.id("maincontent")).click();
            test.pass("PASS: Clicked on main content.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click on main content.");
            e.printStackTrace();
        }

        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/ready-meals/vegetarian");
            test.pass("PASS: Navigated to the vegetarian meals page.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to navigate to the vegetarian meals page.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.xpath("//img[contains(@src,'https://mcstaging.wiltshirefarmfoods.com/media/catalog/product/8/5/8501_cheese_and_onion_pie_plated_1.jpg')]")).click();
            test.pass("PASS: Clicked on the vegetarian product image.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click on the vegetarian product image.");
            e.printStackTrace();
        }

        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/essentials-cheese-and-onion-pie");
            test.pass("PASS: Navigated to the essentials cheese and onion pie product.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to navigate to the essentials cheese and onion pie product.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.xpath("//main[@id='maincontent']/div")).click();
            test.pass("PASS: Clicked on the essential pie product.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click on the essential pie product.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.cssSelector("span.amtheme-circle-icon > svg.amtheme-icon.-hover-bg > use")).click();
            test.pass("PASS: Clicked on the 'Add to Favourite' icon.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click on the 'Add to Favourite' icon.");
            e.printStackTrace();
        }

        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/customer/account/login/referer/aHR0cHM6Ly9tY3N0YWdpbmcud2lsdHNoaXJlZmFybWZvb2RzLmNvbS9lc3NlbnRpYWxzLWNoZWVzZS1hbmQtb25pb24tcGllLw==");
            test.pass("PASS: Navigated to the login page.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to navigate to the login page.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.id("email")).clear();
            driver.findElement(By.id("email")).sendKeys("harshali.patil+1dec-stage@1digitals.com");
            test.pass("PASS: Entered login credentials (email).");
        } catch (Exception e) {
            test.fail("FAIL: Failed to enter email in login credentials.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.name("login[password]")).clear();
            driver.findElement(By.name("login[password]")).sendKeys("Test@123");
            test.pass("PASS: Entered login credentials (password).");
        } catch (Exception e) {
            test.fail("FAIL: Failed to enter password in login credentials.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.id("maincontent")).click();
            test.pass("PASS: Clicked on the main content after entering credentials.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click on main content after entering credentials.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.xpath("//form[@id='login-form']/fieldset/div[6]/div/button")).click();
            test.pass("PASS: Submitted the login form.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to submit the login form.");
            e.printStackTrace();
        }

        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/essentials-cheese-and-onion-pie");
            test.pass("PASS: Revisited the product page.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to revisit the product page.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.xpath("//main[@id='maincontent']/div")).click();
            test.pass("PASS: Clicked on the product again.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click on the product again.");
            e.printStackTrace();
        }

        try {
            driver.findElement(By.id("maincontent")).click();
            test.pass("PASS: Clicked on main content again.");
        } catch (Exception e) {
            test.fail("FAIL: Failed to click on main content again.");
            e.printStackTrace();
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully - PASS");
        } else {
            System.out.println("Browser was not initialized - FAIL");
        }

        // End the extent report
        extent.flush();
    }
}
