package demo;

import demo.utils.ExcelDataProvider;
import demo.wrappers.Wrappers;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

public class TestCases extends ExcelDataProvider {

    ChromeDriver driver;
    Wrappers wrappers;

    @BeforeTest
    public void startBrowser() {

        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY,
                "build/chromedriver.log");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        wrappers = new Wrappers(driver);
    }

    // testCase01
@Test
public void testCase01() {

    wrappers.openUrl("https://www.youtube.com/");
    assert driver.getCurrentUrl().contains("youtube.com");
    wrappers.waitForElement(By.xpath("//*[@id='guide-links-primary']"));
    driver.findElement(
            By.xpath("//*[@id='guide-links-primary']//a[contains(text(),'About')]")
    ).click();
    wrappers.waitForElement(By.tagName("body"));
    String pageText = driver.findElement(By.tagName("body")).getText();

    System.out.println("About Page Content:");
    System.out.println(pageText);
}
  
    // testCase02
 
@Test
public void testCase02() {

    SoftAssert softAssert = new SoftAssert();

    // Open Movies page
    wrappers.openUrl("https://www.youtube.com/feed/storefront?bp=ogUCKAQ%3D");

    // Wait for movie grid container
    wrappers.waitForElement(By.xpath("//*[@id='items']"));

    // Scroll once to load more movies
    wrappers.scrollDown();

    // Get all movie tiles
    List<WebElement> movies = driver.findElements(
            By.xpath("//*[@id='items']/ytd-grid-movie-renderer")
    );

    System.out.println("Total Movies Found: " + movies.size());

    if (!movies.isEmpty()) {

        // Select last movie
        WebElement lastMovie = movies.get(movies.size() - 1);

        String movieText = lastMovie.getText();

        System.out.println("Last Movie Details:");
        System.out.println(movieText);

        // Soft Assert – Mature "A"
        softAssert.assertTrue(
                movieText.contains("A"),
                "Movie is not marked A"
        );

        // Soft Assert – Category
        softAssert.assertTrue(
                movieText.contains("Comedy") ||
                movieText.contains("Animation") ||
                movieText.contains("Drama"),
                "Category not found"
        );
    }

    softAssert.assertAll();
}

    // testCase03
 @Test
public void testCase03() {

    SoftAssert softAssert = new SoftAssert();
    wrappers.openUrl("https://music.youtube.com/");
    wrappers.waitForElement(
            By.xpath("//ytmusic-two-row-item-renderer")
    );

    List<WebElement> playlists =
            driver.findElements(By.xpath("//ytmusic-two-row-item-renderer"));
    if (!playlists.isEmpty()) {
        WebElement lastPlaylist =
                playlists.get(playlists.size() - 1);
        String playlistText = lastPlaylist.getText();
        System.out.println("Last Playlist Details:");
        System.out.println(playlistText);
        String[] lines = playlistText.split("\n");
        int trackCount = 0;
        for (String line : lines) {
            if (line.toLowerCase().contains("song")) {
                String digits = line.replaceAll("[^0-9]", "");
                if (!digits.isEmpty()) {
                    trackCount = Integer.parseInt(digits);
                    break;
                }
            }
        }
        System.out.println("Track Count Found: " + trackCount);
        softAssert.assertTrue(trackCount <= 50,
                "Track count > 50");
    }
    softAssert.assertAll();
}


    // testCase04

    @Test
    public void testCase04() {

        wrappers.openUrl("https://www.youtube.com/news");
        wrappers.waitForElement(By.xpath("//ytd-post-renderer"));
        List<WebElement> posts =
                driver.findElements(By.xpath("//ytd-post-renderer"));
        int totalLikes = 0;
        for (int i = 0; i < Math.min(3, posts.size()); i++) {
            WebElement post = posts.get(i);
            String title =
                    post.findElement(By.id("author-text")).getText();
            String body =
                    post.findElement(By.id("content-text")).getText();
            System.out.println("Title: " + title);
            System.out.println("Body: " + body);
            try {
                String likes =
                        post.findElement(By.id("vote-count-middle")).getText();
                if (!likes.isEmpty())
                    totalLikes += Integer.parseInt(likes);
            } catch (Exception e) {
                totalLikes += 0;
            }
        }

        System.out.println("Total Likes: " + totalLikes);
    }

    // testCase05 (Excel DataProvider)


    @Test(dataProvider = "excelData")
    public void testCase05(String searchItem) {
        wrappers.openUrl("https://www.youtube.com/");
        wrappers.sendKeys(By.name("search_query"), searchItem);
        wrappers.pressEnter(By.name("search_query"));
        long totalViews = 0;
        while (totalViews < 100000000) {
            List<WebElement> videos =
                    driver.findElements(By.xpath("//ytd-video-renderer"));
            for (WebElement video : videos) {
                String text = video.getText();
                if (text.contains("views")) {
                    totalViews += extractViews(text);
                }
            }
            wrappers.scrollDown();
        }
        System.out.println("10Cr views reached for: " + searchItem);
    }

    private long extractViews(String text) {
        try {
            if (text.contains("Cr"))
                return (long)(Double.parseDouble(text.replaceAll("[^0-9.]", "")) * 10000000);
            if (text.contains("M"))
                return (long)(Double.parseDouble(text.replaceAll("[^0-9.]", "")) * 1000000);
            if (text.contains("K"))
                return (long)(Double.parseDouble(text.replaceAll("[^0-9.]", "")) * 1000);
        } catch (Exception e) {
            return 0;
        }
        return 0;
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();
    }
}