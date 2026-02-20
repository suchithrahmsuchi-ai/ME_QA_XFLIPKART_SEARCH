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

    // ==========================
    // TEST CASE 01
    // ==========================
    @Test
    public void testCase01() throws InterruptedException {

        driver.get("https://www.flipkart.com");

        // Close popup using CSS (NO UNICODE)
        try {
            driver.findElement(By.cssSelector("button._2KpZ6l._2doB4z")).click();
        } catch (Exception ignored) {}

        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Washing Machine");
        searchBox.submit();

        driver.findElement(By.xpath("//div[contains(text(),'Popularity')]")).click();

        Thread.sleep(3000);

        List<WebElement> products =
                driver.findElements(By.xpath("//div[contains(@class,'_1AtVbE')]"));

        int count = 0;

        for (WebElement product : products) {

            try {
                WebElement ratingElement =
                        product.findElement(By.xpath(".//div[contains(@class,'_3LWZlK')]"));

                String ratingText = ratingElement.getText();
                double rating = Double.parseDouble(ratingText);

                if (rating <= 4.0) {
                    count++;
                }

            } catch (Exception ignored) {}
        }

        System.out.println("Items with rating <= 4 stars: " + count);
    }

    // ==========================
    // TEST CASE 02
    // ==========================
    @Test
    public void testCase02() throws InterruptedException {

        driver.get("https://www.flipkart.com");

        try {
            driver.findElement(By.cssSelector("button._2KpZ6l._2doB4z")).click();
        } catch (Exception ignored) {}

        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("iPhone");
        searchBox.submit();

        Thread.sleep(3000);

        List<WebElement> products =
                driver.findElements(By.xpath("//div[contains(@class,'_1AtVbE')]"));

        for (WebElement product : products) {

            try {

                WebElement discountElement =
                        product.findElement(By.xpath(".//div[contains(text(),'% off')]"));

                String discountText = discountElement.getText();
                String cleanDiscount = discountText.replaceAll("[^0-9]", "");
                int discount = Integer.parseInt(cleanDiscount);

                if (discount > 17) {

                    WebElement titleElement =
                            product.findElement(By.xpath(".//div[contains(@class,'_4rR01T')]"));

                    String titleText = titleElement.getText();

                    System.out.println("Title: " + titleText);
                    System.out.println("Discount: " + discount + "%");
                    System.out.println("----------------");
                }

            } catch (Exception ignored) {}
        }
    }

    // ==========================
    // TEST CASE 03
    // ==========================
    @Test
    public void testCase03() throws InterruptedException {

        driver.get("https://www.flipkart.com");

        try {
            driver.findElement(By.cssSelector("button._2KpZ6l._2doB4z")).click();
        } catch (Exception ignored) {}

        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Coffee Mug");
        searchBox.submit();

        Thread.sleep(3000);

        // Click 4 rating filter WITHOUT special characters
        List<WebElement> ratingFilters =
                driver.findElements(By.xpath("//div[@title]"));

        for (WebElement filter : ratingFilters) {
            String titleAttr = filter.getAttribute("title");
            if (titleAttr != null && titleAttr.contains("4")) {
                filter.click();
                break;
            }
        }

        Thread.sleep(3000);

        List<WebElement> products =
                driver.findElements(By.xpath("//div[contains(@class,'_1AtVbE')]"));

        int printed = 0;

        for (WebElement product : products) {

            if (printed == 5) break;

            try {

                WebElement titleElement =
                        product.findElement(By.xpath(".//a[contains(@class,'s1Q9rs')]"));

                WebElement reviewElement =
                        product.findElement(By.xpath(".//span[contains(@class,'_2_R_DZ')]"));

                WebElement imageElement =
                        product.findElement(By.xpath(".//img[contains(@class,'_396cs4')]"));

                String titleText = titleElement.getText();
                String reviewText = reviewElement.getText();
                String imageUrl = imageElement.getAttribute("src");

                System.out.println("Title: " + titleText);
                System.out.println("Reviews: " + reviewText);
                System.out.println("Image URL: " + imageUrl);
                System.out.println("----------------");

                printed++;

            } catch (Exception ignored) {}
        }
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}