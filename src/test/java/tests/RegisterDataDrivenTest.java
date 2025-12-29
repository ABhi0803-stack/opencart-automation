package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;
import utilities.DataProviders;

public class RegisterDataDrivenTest extends BaseTest {

    @Test(dataProvider = "registerData", dataProviderClass = DataProviders.class)
    public void testRegisterUsers(String firstName, String lastName, String email, String password) {

        HomePage home = new HomePage(driver);
        RegisterPage register = new RegisterPage(driver);

        home.goToRegister();
        register.register(firstName, lastName, email, password);

        Assert.assertTrue(register.isRegistrationSuccess(), "Registration failed!");
    }
}