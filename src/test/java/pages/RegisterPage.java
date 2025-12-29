package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    private WebDriver driver;

    private By firstName = By.id("input-firstname");
    private By lastName = By.id("input-lastname");
    private By email = By.id("input-email");
    private By telephone = By.id("input-telephone");
    private By password = By.id("input-password");
    private By confirmPassword = By.id("input-confirm");
    private By privacyCheckbox = By.name("agree");
    private By continueBtn = By.xpath("//input[@value='Continue']");

    private By successMessage = By.xpath("//h1[text()='Your Account Has Been Created!']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void register(String fName, String lName, String emailId, String pwd) {

        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(email).sendKeys(emailId);
        driver.findElement(telephone).sendKeys("9999999999");
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(confirmPassword).sendKeys(pwd);

        driver.findElement(privacyCheckbox).click();
        driver.findElement(continueBtn).click();
    }

    public boolean isRegistrationSuccess() {
        return driver.findElements(successMessage).size() > 0;
    }
}
