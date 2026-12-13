
package tests;

import config.ConfigReader;
import driver.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import base.BaseTest;
public class LoginTests extends BaseTest {

    @Test
    public void validLoginTest() {

        DriverFactory.getDriver().get(
                ConfigReader.getProperty("base.url")
        );

        LoginPage loginPage = new LoginPage();
        loginPage.login("Admin", "admin123");

        DashboardPage dashboardPage = new DashboardPage();
        dashboardPage.waitForDashboard();

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Dashboard should be displayed after valid login"
        );
    }

    @Test
    public void invalidLoginTest() {

        DriverFactory.getDriver().get(
                ConfigReader.getProperty("base.url")
        );

        LoginPage loginPage = new LoginPage();
        loginPage.login("WrongUser", "wrongPassword");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Invalid credentials"
        );
    }

    @Test
    public void emptyLoginTest() {

        DriverFactory.getDriver().get(
                ConfigReader.getProperty("base.url")
        );

        LoginPage loginPage = new LoginPage();
        loginPage.clickLogin();

        Assert.assertTrue(
                loginPage.isRequiredMessageDisplayed(),
                "Required validation messages should be displayed"
        );
    }
}

