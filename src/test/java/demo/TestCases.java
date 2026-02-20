package demo;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.*;

public class TestCases {

    WebDriver driver;

    @BeforeClass
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/145.0.0.0 Safari/537.36");

        LoggingPreferences logPrefs = new LoggingPreferences();
        logPrefs.enable(LogType.BROWSER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logPrefs);

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ================= TEST CASE 01 =================
    @Test
    public void testCase01() throws InterruptedException {

        System.out.println("Test Case 1 - Look for high rated Washing Machines");

        driver.get("https://www.flipkart.com");

        try {
            driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();
        } catch (Exception ignored) {}

        System.out.println("Navigated to the flipkart");

        driver.findElement(By.name("q")).sendKeys("Washing Machine");
        driver.findElement(By.name("q")).submit();

        System.out.println("Typed Washing Machine into search box");

        Thread.sleep(4000);

        List<WebElement> ratings =
                driver.findElements(By.xpath("//div[contains(@class,'_3LWZlK')]"));

        int count = 0;
        for (WebElement r : ratings) {
            try {
                double value = Double.parseDouble(r.getText());
                if (value <= 4.0) count++;
            } catch (Exception ignored) {}
        }

        System.out.println("Got 4 star and lower rated products");
    }

    // ================= TEST CASE 02 =================
    @Test
    public void testCase02() throws InterruptedException {

        System.out.println("Test Case 2 - Look for phones with certain discount");

        driver.get("https://www.flipkart.com");

        try {
            driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();
        } catch (Exception ignored) {}

        driver.findElement(By.name("q")).sendKeys("iPhone");
        driver.findElement(By.name("q")).submit();

        System.out.println("Typed iPhone into search box");

        Thread.sleep(4000);

        List<WebElement> discounts =
                driver.findElements(By.xpath("//div[contains(text(),'% off')]"));

        for (WebElement d : discounts) {
            try {
                String clean = d.getText().replaceAll("[^0-9]", "");
                int value = Integer.parseInt(clean);
                if (value > 17) break;
            } catch (Exception ignored) {}
        }

        System.out.println("Got discounts for the phones");
    }

    // ================= TEST CASE 03 =================
    @Test
    public void testCase03() throws InterruptedException {

        System.out.println("Test Case 3 - Look for coffee mugs with certain discount");

        driver.get("https://www.flipkart.com");

        try {
            driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();
        } catch (Exception ignored) {}

        driver.findElement(By.name("q")).sendKeys("Coffee Mug");
        driver.findElement(By.name("q")).submit();

        System.out.println("Typed Coffee Mug into search box");

        Thread.sleep(4000);

        List<WebElement> reviews =
                driver.findElements(By.xpath("//span[contains(@class,'_2_R_DZ')]"));

        System.out.println("Got review cound for the coffee mugs");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}