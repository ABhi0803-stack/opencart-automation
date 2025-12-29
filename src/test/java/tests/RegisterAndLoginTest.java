package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;
import pages.LoginPage;

import java.util.UUID;

public class RegisterAndLoginTest extends BaseTest {

    @Test
    public void testRegisterAndLogin() {

        String email = "user" + UUID.randomUUID() + "@test.com";

        HomePage home = new HomePage(driver);
        RegisterPage register = new RegisterPage(driver);
        LoginPage login = new LoginPage(driver);

       
        home.goToRegister();
        register.register("Rangaraju", "Test", email, "password123");

        Assert.assertTrue(register.isRegistrationSuccess(), "Registration failed!");

       
        home.goToLogin();
        login.login(email, "password123");

        Assert.assertTrue(login.isLoginSuccessful(), "Login failed!");
    }
}