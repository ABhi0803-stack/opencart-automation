package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    private By myAccountDropdown = By.xpath("//span[text()='My Account']");
    private By registerLink = By.linkText("Register");
    private By loginLink = By.linkText("Login");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickMyAccount() {
        driver.findElement(myAccountDropdown).click();
    }

    public void goToRegister() {
        clickMyAccount();
        driver.findElement(registerLink).click();
    }

    public void goToLogin() {
        clickMyAccount();
        driver.findElement(loginLink).click();
    }
    
    private By searchBox = By.name("search");
    private By searchBtn = By.cssSelector("button.btn.btn-default.btn-lg");

    public void search(String product) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchBtn).click();
    }
}

