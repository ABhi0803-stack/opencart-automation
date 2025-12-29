package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private WebDriver driver;

    private By cartLink = By.xpath("//a[contains(text(),'Shopping Cart')]");
    private By productRow = By.cssSelector("table.table tbody tr");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openCart() {
        driver.findElement(cartLink).click();
    }

    public boolean isProductPresent() {
        return driver.findElements(productRow).size() > 0;
    }
}