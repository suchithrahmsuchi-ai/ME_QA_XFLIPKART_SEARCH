package demo.wrappers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class Wrappers {

    WebDriver driver;
    WebDriverWait wait;

    public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Open URL
    public void openUrl(String url) {
        driver.get(url);
    }

    // Close login popup if present
    public void closeLoginPopup() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'✕')]"))).click();
        } catch (Exception ignored) {}
    }

    // Search product
    public void searchProduct(String product) {
        WebElement search = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("q")));
        search.clear();
        search.sendKeys(product);
        search.sendKeys(Keys.ENTER);
    }

    // Click element by visible text
    public void clickByText(String text) {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[text()='" + text + "']"))).click();
    }

    // Get list of elements
    public List<WebElement> getElements(By locator) {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }
}
