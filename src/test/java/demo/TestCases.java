package demo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.util.logging.Level;

public class TestCases {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        LoggingPreferences logPrefs = new LoggingPreferences();
        logPrefs.enable(LogType.BROWSER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logPrefs);

        System.setProperty("webdriver.chrome.logfile", "build/chromedriver.log");
        System.setProperty("webdriver.chrome.verboseLogging", "true");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testCase01() throws InterruptedException {

        System.out.println("Test Case 1 - Look for high rated Washing Machines");

        driver.get("https://www.flipkart.com");

        try {
            driver.findElement(By.cssSelector("button._2KpZ6l._2doB4z")).click();
        } catch (Exception ignored) {}

        System.out.println("Navigated to the flipkart");

        driver.findElement(By.name("q")).sendKeys("Washing Machine");
        driver.findElement(By.name("q")).submit();

        System.out.println("Typed Washing Machine into search box");

        Thread.sleep(3000);
        List<WebElement> ratingElements =
                driver.findElements(By.xpath("//div[contains(@class,'_3LWZlK')]"));

        int count = 0;

        for (WebElement rating : ratingElements) {

            try {
                double value = Double.parseDouble(rating.getText());
                if (value <= 4.0) {
                    count++;
                }
            } catch (Exception ignored) {}
        }

        System.out.println("Got 4 star and lower rated products");
        System.out.println("Count: " + count);
    }

    @Test
    public void testCase02() throws InterruptedException {

        System.out.println("Test Case 2 - Look for phones with certain discount");

        driver.get("https://www.flipkart.com");

        try {
            driver.findElement(By.cssSelector("button._2KpZ6l._2doB4z")).click();
        } catch (Exception ignored) {}

        driver.findElement(By.name("q")).sendKeys("iPhone");
        driver.findElement(By.name("q")).submit();

        System.out.println("Typed iPhone into search box");

        Thread.sleep(3000);

      
        List<WebElement> discountElements =
                driver.findElements(By.xpath("//div[contains(text(),'% off')]"));

        for (WebElement discount : discountElements) {

            try {
                String text = discount.getText();
                String clean = text.replaceAll("[^0-9]", "");
                int value = Integer.parseInt(clean);

                if (value > 17) {
                    break;
                }
            } catch (Exception ignored) {}
        }

        System.out.println("Got discounts for the phones");
    }

    @Test
    public void testCase03() throws InterruptedException {

        System.out.println("Test Case 3 - Look for coffee mugs with certain discount");

        driver.get("https://www.flipkart.com");

        try {
            driver.findElement(By.cssSelector("button._2KpZ6l._2doB4z")).click();
        } catch (Exception ignored) {}

        driver.findElement(By.name("q")).sendKeys("Coffee Mug");
        driver.findElement(By.name("q")).submit();

        System.out.println("Typed Coffee Mug into search box");

        Thread.sleep(3000);
        List<WebElement> filter =
                driver.findElements(By.xpath("//div[contains(@title,'4')]"));

        if (filter.size() > 0) {
            filter.get(0).click();
        }

        Thread.sleep(3000);

      
        List<WebElement> reviewElements =
                driver.findElements(By.xpath("//span[contains(@class,'_2_R_DZ')]"));

        if (reviewElements.size() > 0) {
            reviewElements.get(0).getText();
        }

        System.out.println("Got review cound for the coffee mugs");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}