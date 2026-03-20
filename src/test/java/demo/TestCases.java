package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.*;
//import test.java.demo.wrappers.FlipkartUtils;
public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */

    @Test(priority = 1, description = "Verify the sorting functionality by popularity for search term 'washing machine'. Print the count of items with a rating less than or equal to 4 stars.")
    public void testCase01() {
        // Launch chrome browser
        // Navigate to https://www.flipkart.com
        driver.get("https://www.flipkart.com");

        // Close login popup
        FlipkartUtils.closeLoginPopup(driver, By.xpath("//p[contains(text(), 'access to your Orders')]/../../../../span"));

        // Search "washing machine" and press enter
        String searchProduct = "Washing Machine";
        ActionsWrapper.sendKeysAW(driver, By.xpath("//input[contains(@name, 'q')]"), searchProduct);

        // Click on sort by popularity
        String sortBy = "Popularity";
        ActionsWrapper.clickAW(driver, By.xpath("//span[contains(text(), 'Sort By')]/following-sibling::div[contains(text(), '"+ sortBy +"')]"));
        FlipkartUtils.getProductsCountWithRating(driver, "<=", 4);
    }

    @Test(priority = 2, description = "Verify the visibility of titles and discounts for items with more than 17% discount when searching for 'iPhone'. Print the titles and discount percentages.")
    public void testCase02() {
        // Launch chrome browser
        // Navigate to https://www.flipkart.com
        driver.get("https://www.flipkart.com");

        // Close login popup
        FlipkartUtils.closeLoginPopup(driver, By.xpath("//p[contains(text(), 'access to your Orders')]/../../../../span"));

        // Search "iphone" and press enter
        String searchProduct = "iPhone";
        ActionsWrapper.sendKeysAW(driver, By.xpath("//input[contains(@name, 'q')]"), searchProduct);


        FlipkartUtils.getTitleAndDiscountPercent(driver, ">", 17);
    }

    @Test(priority = 3, description = "Verify the filter functionality for the search term 'coffee mug'. Select 4 stars and above and print the title and image URL of the 5 items with the highest number of reviews.")
    public void testCase03() {
        // Launch chrome browser
        // Navigate to https://www.flipkart.com
        driver.get("https://www.flipkart.com");

        // Close login popup
        FlipkartUtils.closeLoginPopup(driver, By.xpath("//p[contains(text(), 'access to your Orders')]/../../../../span"));

        // Search "coffee mug" and press enter
        String searchProduct = "Coffee Mug";
        ActionsWrapper.sendKeysAW(driver, By.xpath("//input[contains(@name, 'q')]"), searchProduct);

        // Click on 4 star and above checkbox
        int stars = 4;
        ActionsWrapper.clickAW(driver, By.xpath("//div[contains(@title, '"+ stars +"') and contains(@title, '& above')]"));

        // Refresh page
        driver.navigate().refresh();

        // Store title and image url of 5 items with highest number of reviews
        FlipkartUtils.getTitleAndImageUrl(driver, 5);
    }

    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}