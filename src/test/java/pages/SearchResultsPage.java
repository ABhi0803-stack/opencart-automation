package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilities.WaitUtils;

public class SearchResultsPage {

    private WebDriver driver;

    private By productNames = By.cssSelector(".product-thumb h4 a");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openProduct(String productName) {

        for (WebElement product : driver.findElements(productNames)) {
            if (product.getText().equalsIgnoreCase(productName)) {
                product.click();
                return;
            }
        }

        throw new RuntimeException("Product not found: " + productName);
    }
}