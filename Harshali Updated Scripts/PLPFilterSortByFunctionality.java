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

public class PLPFilterSortByFunctionality {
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
        sparkReporter = new ExtentSparkReporter("PLP Filter & Sort by functionality.html");
        extent.attachReporter(sparkReporter);
    }

    @Test
    public void testPLPFilterSortByFunctionality() throws Exception {
        // Create a new test instance for ExtentReport
        test = extent.createTest("testPLPFilterSortByFunctionality");

        try {
            driver.get("https://mcstaging.wiltshirefarmfoods.com/");
            test.info("Navigated to the website");
            test.pass("Website loaded successfully");

            try {Thread.sleep(2000);
                driver.findElement(By.id("onetrust-accept-btn-handler")).click();
                test.info("Accepted cookies");
                test.pass("Cookies accepted");
            } catch (Exception e) {
                test.fail("Failed to accept cookies: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.xpath("//header[@id='ammenu-header-container']/div[3]/div[2]/div/div[2]/div/nav/ul/li/a/p")).click();
                test.info("Clicked on the menu");
                test.pass("Menu opened successfully");
            } catch (Exception e) {
                test.fail("Failed to open menu: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.xpath("//div[@id='category-node-3']/div[2]/div/div[3]/ul/li/a/p/span")).click();
                test.info("Clicked on a category");
                test.pass("Category opened successfully");
            } catch (Exception e) {
                test.fail("Failed to click on category: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.cssSelector("#js-dpm-CloseButton > svg.amtheme-icon > use")).click();
                test.info("Closed pop-up");
                test.pass("Pop-up closed successfully");
            } catch (Exception e) {
                test.fail("Failed to close pop-up: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.xpath("//div[@id='amasty-shopby-product-list']/div[2]/ol/li[2]/div/div[2]/div/div[2]/form/button/span")).click();
                test.info("Applied filter");
                test.pass("Filter applied successfully");
            } catch (Exception e) {
                test.fail("Failed to apply filter: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.xpath("//div[@id='narrow-by-list']/div/div[2]/ol/form/li/a/span")).click();
                test.info("Clicked filter option");
                test.pass("Filter option clicked successfully");
            } catch (Exception e) {
                test.fail("Failed to click filter option: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.xpath("//div[@id='narrow-by-list']/div[2]/div[2]/ol/form/li/a/span")).click();
                test.info("Clicked another filter option");
                test.pass("Another filter option clicked successfully");
            } catch (Exception e) {
                test.fail("Failed to click another filter option: " + e.getMessage());
            }

            try {Thread.sleep(3000);
                driver.findElement(By.id("sorter")).click();
                new Select(driver.findElement(By.id("sorter"))).selectByVisibleText("Price: Low to High");
                test.info("Sorted by Price: Low to High");
                test.pass("Sorted by Price: Low to High successfully");
            } catch (Exception e) {
                test.fail("Failed to sort by Price: Low to High: " + e.getMessage());
            }

            try {Thread.sleep(3000);
                driver.findElement(By.id("sorter")).click();
                new Select(driver.findElement(By.id("sorter"))).selectByVisibleText("Weight: High to Low");
                test.info("Sorted by Weight: High to Low");
                test.pass("Sorted by Weight: High to Low successfully");
            } catch (Exception e) {
                test.fail("Failed to sort by Weight: High to Low: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.id("sorter")).click();
                new Select(driver.findElement(By.id("sorter"))).selectByVisibleText("Sort by: Name");
                test.info("Sorted by Name");
                test.pass("Sorted by Name successfully");
            } catch (Exception e) {
                test.fail("Failed to sort by Name: " + e.getMessage());
            }

            WebElement clearAllButton = driver.findElement(By.xpath("(//a[@title='Clear All'])"));
            if (clearAllButton.isDisplayed() && clearAllButton.isEnabled()) {
                clearAllButton.click();
                test.info("Cleared all filters");
                test.pass("Filters cleared successfully");
            } else {
                test.fail("Clear All button is not visible or not clickable");
            }

            try {Thread.sleep(3000);
                driver.findElement(By.id("sorter")).click();
                new Select(driver.findElement(By.id("sorter"))).selectByVisibleText("Sort by: Brochure Code");
                test.info("Sorted by Brochure Code");
                test.pass("Sorted by Brochure Code successfully");
            } catch (Exception e) {
                test.fail("Failed to sort by Brochure Code: " + e.getMessage());
            }

            try {Thread.sleep(2000);
                driver.findElement(By.id("sorter")).click();
                new Select(driver.findElement(By.id("sorter"))).selectByVisibleText("Weight: Low to High");
                test.info("Sorted by Weight: Low to High");
                test.pass("Sorted by Weight: Low to High successfully");
            } catch (Exception e) {
                test.fail("Failed to sort by Weight: Low to High: " + e.getMessage());
            }

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement page3Link = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@title='Page 3'])")));
            page3Link.click();
            test.info("Navigated to Page 3");
            test.pass("Page 3 opened successfully");


            try {Thread.sleep(2000);
                driver.findElement(By.xpath("//div[@id='amasty-shopby-product-list']/div[3]/div/a")).click();
                test.info("Clicked on product");
                test.pass("Product clicked successfully");
            } catch (Exception e) {
                test.fail("Failed to click on product: " + e.getMessage());
            }

            test.pass("Test completed successfully");  // Mark the test as passed
        } catch (Exception e) {
            test.fail("Test failed due to exception: " + e.getMessage());  // Mark the test as failed
            throw e;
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
