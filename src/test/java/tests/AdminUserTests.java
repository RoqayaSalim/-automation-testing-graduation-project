
package tests;

import config.ConfigReader;
import driver.DriverFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminUserPage;
import pages.LoginPage;
import base.BaseTest;
import java.time.Duration;

public class AdminUserTests extends BaseTest {

    @Test
    public void openAddUserFormTest() {

        // Open OrangeHRM
        DriverFactory.getDriver().get(
                ConfigReader.getProperty("base.url")
        );

        // Login
        LoginPage loginPage = new LoginPage();
        loginPage.login("Admin", "admin123");

        // Open Admin Users page
        DriverFactory.getDriver().get(
                ConfigReader.getProperty("base.url")
                        + "admin/viewSystemUsers"
        );

        // Click Add
        AdminUserPage adminUsersPage =
                new AdminUserPage();

        adminUsersPage.clickAdd();

        // Wait for Add User page
        int waitTime = Integer.parseInt(
                ConfigReader.getProperty("explicit.wait")
        );

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(waitTime)
        );

        wait.until(
                ExpectedConditions.urlContains(
                        "admin/saveSystemUser"
                )
        );

        // Verify navigation
        Assert.assertTrue(
                DriverFactory.getDriver()
                        .getCurrentUrl()
                        .contains("admin/saveSystemUser"),
                "Add User form should be opened"
        );
    }
}

