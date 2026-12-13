
package tests;

import config.ConfigReader;
import driver.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AddEmployeePage;
import pages.LoginPage;
import pages.PimPage;
import utils.EmployeeNameFactory;
import base.BaseTest;
public class AddEmployeeTests extends BaseTest {

    @Test
    public void addEmployeeTest() {

        // Open OrangeHRM
        DriverFactory.getDriver().get(
                ConfigReader.getProperty("base.url")
        );

        // Login
        LoginPage loginPage = new LoginPage();
        loginPage.login("Admin", "admin123");

        // Open PIM page
        DriverFactory.getDriver().get(
                ConfigReader.getProperty("base.url")
                        + "pim/viewEmployeeList"
        );

        PimPage pimPage = new PimPage();
        pimPage.clickAdd();

        // Generate employee data
        String firstName =
                EmployeeNameFactory.generateFirstName();

        String middleName = "Test";

        String lastName =
                EmployeeNameFactory.generateLastName();

        // Add employee
        AddEmployeePage addEmployeePage =
                new AddEmployeePage();

        addEmployeePage.addEmployee(
                firstName,
                middleName,
                lastName
        );

        // Verify result
        Assert.assertTrue(
                addEmployeePage.isPersonalDetailsDisplayed(),
                "Personal Details page should be displayed after adding employee"
        );
    }
}

