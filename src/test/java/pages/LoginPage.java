package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By email = By.id("input-email");
    private By password = By.id("input-password");
    private By loginBtn = By.xpath("//input[@value='Login']");

    private By myAccountText = By.xpath("//h2[text()='My Account']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String emailId, String pwd) {
        driver.findElement(email).sendKeys(emailId);
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(loginBtn).click();
    }

    public boolean isLoginSuccessful() {
        return driver.findElements(myAccountText).size() > 0;
    }
}

