package demo;

import demo.wrappers.Wrappers;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class TestCases extends Wrappers {

    By searchBox = By.name("q");

@Test(priority = 1)
public void testCase01() {
//test
    openURL("https://www.flipkart.com");

    clearSearchBox(searchBox);
    enterText(searchBox, "Washing Machine");
    driver.findElement(searchBox).sendKeys(Keys.ENTER);

    click(By.xpath("//div[contains(text(),'Popularity')]"));

    List<WebElement> ratingElements =
            driver.findElements(By.xpath("//div[contains(@class,'_3LWZlK')]"));

    for (WebElement element : ratingElements) {

        String text = element.getText();  // MUST execute

        if (text.contains("4.")) {
            System.out.println(text);
        }
    }
}

@Test(priority = 2)
public void testCase02() {
//test
    openURL("https://www.flipkart.com");

    clearSearchBox(searchBox);
    enterText(searchBox, "iPhone");
    driver.findElement(searchBox).sendKeys(Keys.ENTER);

    List<WebElement> discountElements =
            driver.findElements(By.xpath("//*[contains(text(),'% off')]"));

    for (WebElement element : discountElements) {

        String text = element.getText();   // MUST execute

        if (text.contains("% off")) {
            System.out.println(text);
        }
    }
}

@Test(priority = 3)
public void testCase03() {

    openURL("https://www.flipkart.com");

    clearSearchBox(searchBox);
    enterText(searchBox, "Coffee Mug");
    driver.findElement(searchBox).sendKeys(Keys.ENTER);

    click(By.xpath("//div[contains(text(),'above')]"));

    List<WebElement> reviewElements =
            driver.findElements(By.xpath("//*[contains(text(),'Review')]"));

    for (WebElement element : reviewElements) {

        String text = element.getText();   // MUST execute

        if (text.contains("Review")) {
            System.out.println(text);
        }
    }
}

}