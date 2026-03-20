package demo.wrappers;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartUtils {

    public static void logStatus(String methodName, String message) {
        System.out.println(String.format("%s | %s | %s", getDateTime("yyyy-MM-dd HH:mm:ss"), methodName, message));
    }

    public static void logStatus(String testCaseID, String testStep, String testMessage, String testStatus) {
        System.out.println(String.format("%s | %s | %s | %s | %s", getDateTime("yyyy-MM-dd HH:mm:ss"), testCaseID,
                testStep, testMessage, testStatus));
    }

    public static String getDateTime(String formatPattern) {
        LocalDateTime now = LocalDateTime.now();
        String formattedString = now.format(DateTimeFormatter.ofPattern(formatPattern));
        return formattedString;
    }

    public static void closeLoginPopup(WebDriver driver, By locator) {
        try {
            logStatus("closeLoginPopup", "Closing login popup");

            // Setting up WebDriverWait with a timeout of 3 seconds
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

            // Waiting for the login popup window to be visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

            // Locating the login popup window element
            WebElement element = driver.findElement(locator);

            // Clicking to close it
            element.click();
        } catch (Exception e) {
        }
    }

    public static void getProductsCountWithRating(WebDriver driver, String operator, int ratings) {
        try {
            logStatus("getProductsCountWithRating",
                    String.format("Getting product count with rating %s %s", operator, ratings));

            // Finding elements matching the rating criteria
            List<WebElement> ratingList = driver.findElements(
                    By.xpath("//span[contains(@id, 'productRating')]/div[text() " + operator + " " + ratings + "]"));

            logStatus("getProductsCountWithRating",
                    String.format("Products count with rating %s %s are %d", operator, ratings, ratingList.size()));
        } catch (Exception e) {
            logStatus("getProductsCountWithRating", "Exception");
        }
    }

    public static void getTitleAndDiscountPercent(WebDriver driver, String operator, int discount) {
    try {
        logStatus("getTitleAndDiscountPercent",
                String.format("Getting products with discount %s %d%%", operator, discount));

        List<WebElement> discounts = driver.findElements(By.xpath("//span[contains(text(), '% off')]"));

        for (WebElement discountEl : discounts) {
            String text = discountEl.getText().replaceAll("[^0-9]", "").trim();

            int value;
            try {
                value = Integer.parseInt(text);
            } catch (Exception e) {
                continue; // skip invalid
            }

            boolean match = false;
            switch (operator) {
                case ">":
                    match = value > discount;
                    break;
                case "<":
                    match = value < discount;
                    break;
                case ">=":
                    match = value >= discount;
                    break;
                case "<=":
                    match = value <= discount;
                    break;
                case "=":
                    match = value == discount;
                    break;
            }

            if (!match) continue;

            WebElement parent = discountEl.findElement(By.xpath("./ancestor::div[contains(@data-tkid,'.SEARCH')]"));
            WebElement titleEl = parent.findElement(By.xpath(".//div[contains(@class,'_4rR01T') or contains(@class,'s1Q9rs')]"));

            System.out.printf("Title: %s\nDiscount: %d%%\n------------------------\n",
                    titleEl.getText(), value);
        }

    } catch (Exception e) {
        logStatus("getTitleAndDiscountPercent", "Exception: " + e.getMessage());
    }
}


    public static void getTitleAndImageUrl(WebDriver driver, int topReviews) {
        try {
            logStatus("getTitleAndImageUrl", "Getting title and image url with highest number of reviews");

            // Creating a map to store product elements and their corresponding ratings
            Map<WebElement, String> map = new HashMap<>();

            // Finding parent elements of products and their associated review elements
            List<WebElement> productParents = driver.findElements(By.xpath("//div[contains(@data-tkid, '.SEARCH')]"));
            List<WebElement> productReviews = driver
                    .findElements(By.xpath(".//span[contains(@id, 'productRating')]/following-sibling::span"));

            // Populating the map with product elements and their ratings
            for (int i = 0; i < productParents.size(); i++) {
                WebElement productParent = productParents.get(i);
                WebElement productReview = productReviews.get(i);
                String ratingText = productReview.getText().replaceAll("[(),]", "");
                map.put(productParent, ratingText);
            }

            // Sorting the map by ratings in descending order
            TreeMap<WebElement, String> sortedMap = new TreeMap<>(new Comparator<WebElement>() {
                @Override
                public int compare(WebElement e1, WebElement e2) {
                    double rating1 = Double.parseDouble(map.get(e1));
                    double rating2 = Double.parseDouble(map.get(e2));
                    return Double.compare(rating2, rating1);
                }
            });
            sortedMap.putAll(map);

            // Iterating over the sorted map and printing information for the specified
            // number of topRated products
            int count = 0;
            for (Map.Entry<WebElement, String> entry : sortedMap.entrySet()) {
                if (count >= topReviews) {
                    break;
                }
                WebElement key = entry.getKey();
                String value = entry.getValue();
                String title = key.findElement(By.xpath("./a[2]")).getText();
                String imageUrl = key.findElement(By.xpath("./a//img")).getAttribute("src");
                System.out.println(String.format("Title: %s\nReviews: %s\nImage url: %s\n", title, value, imageUrl));
                count++;
            }
        } catch (Exception e) {
            logStatus("getTitleAndImageUrl", "Exception \n" + e.getMessage());
        }
    }
}