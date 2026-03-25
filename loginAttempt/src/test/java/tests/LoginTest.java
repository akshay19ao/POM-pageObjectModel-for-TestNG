package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.DashboardPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Valid login test", groups = {"smoke"})
    public void validLoginTest() {

        LoginPage login = new LoginPage(driver);

        login.enterUsername("student");
        login.enterPassword("Password123");
        login.clickLogin();

        DashboardPage dashboard = new DashboardPage(driver);

        String message = dashboard.getWelcomeMessage();

        Assert.assertEquals(message, "Logged In Successfully");
    }

    @Test(priority = 2, description = "Invalid login test", groups = {"regression"})
    public void invalidLoginTest() {

        driver.navigate().back();

        LoginPage login = new LoginPage(driver);

        login.enterUsername("wrong");
        login.enterPassword("wrong123");
        login.clickLogin();

        String error = login.getErrorMessage();

        Assert.assertTrue(error.contains("Your username is invalid!"));
    }
}