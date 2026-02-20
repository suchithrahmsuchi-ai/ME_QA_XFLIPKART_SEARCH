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

    driver.get("https://www.flipkart.com");

    try {
        driver.findElement(By.cssSelector("button._2KpZ6l._2doB4z")).click();
    } catch (Exception ignored) {}

    driver.findElement(By.name("q")).sendKeys("Washing Machine");
    driver.findElement(By.name("q")).submit();

    driver.findElement(By.xpath("//div[contains(text(),'Popularity')]")).click();

    Thread.sleep(3000);

    List<WebElement> ratings =
            driver.findElements(By.xpath("//div[contains(@class,'_3LWZlK')]"));

    int count = 0;

    for (WebElement ratingElement : ratings) {

        String ratingText = ratingElement.getText();
        double rating = Double.parseDouble(ratingText);

        if (rating <= 4.0) {
            count++;
        }
    }

    System.out.println("Items with rating <= 4 stars: " + count);
}

   @Test
public void testCase02() throws InterruptedException {

    driver.get("https://www.flipkart.com");

    try {
        driver.findElement(By.cssSelector("button._2KpZ6l._2doB4z")).click();
    } catch (Exception ignored) {}

    driver.findElement(By.name("q")).sendKeys("iPhone");
    driver.findElement(By.name("q")).submit();

    Thread.sleep(3000);

    List<WebElement> discounts =
            driver.findElements(By.xpath("//div[contains(text(),'% off')]"));

    for (WebElement discountElement : discounts) {

        String discountText = discountElement.getText();
        String clean = discountText.replaceAll("[^0-9]", "");
        int discount = Integer.parseInt(clean);

        if (discount > 17) {

            WebElement title =
                    discountElement.findElement(
                            By.xpath("./ancestor::div[contains(@class,'_1AtVbE')]//div[contains(@class,'_4rR01T')]")
                    );

            System.out.println("Title: " + title.getText());
            System.out.println("Discount: " + discount + "%");
            System.out.println("----------------");
        }
    }
}

  @Test
public void testCase03() throws InterruptedException {

    driver.get("https://www.flipkart.com");

    try {
        driver.findElement(By.cssSelector("button._2KpZ6l._2doB4z")).click();
    } catch (Exception ignored) {}

    driver.findElement(By.name("q")).sendKeys("Coffee Mug");
    driver.findElement(By.name("q")).submit();

    Thread.sleep(3000);

    driver.findElement(By.xpath("//div[contains(@title,'4')]")).click();

    Thread.sleep(3000);

    List<WebElement> reviewElements =
            driver.findElements(By.xpath("//span[contains(@class,'_2_R_DZ')]"));

    int printed = 0;

    for (WebElement review : reviewElements) {

        if (printed == 5) break;

        WebElement container =
                review.findElement(By.xpath("./ancestor::div[contains(@class,'_1AtVbE')]"));

        WebElement title =
                container.findElement(By.xpath(".//a[contains(@class,'s1Q9rs')]"));

        WebElement image =
                container.findElement(By.xpath(".//img[contains(@class,'_396cs4')]"));

        System.out.println("Title: " + title.getText());
        System.out.println("Reviews: " + review.getText());
        System.out.println("Image URL: " + image.getAttribute("src"));
        System.out.println("----------------");

        printed++;
    }
}

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}