
package pages;

import org.openqa.selenium.By;

public class PimPage extends BasePage {

    private final By addButton =
            By.xpath("//button[normalize-space()='Add']");

    private final By employeeListHeader =
            By.xpath("//h5[normalize-space()='Employee Information']");

    private final By employeeNameField =
            By.xpath("//label[text()='Employee Name']/following::input[1]");

    private final By employeeIdField =
            By.xpath("//label[text()='Employee Id']/following::input[1]");

    private final By searchButton =
            By.xpath("//button[normalize-space()='Search']");

    private final By resetButton =
            By.xpath("//button[normalize-space()='Reset']");

    private final By noRecordsMessage =
            By.xpath("//*[contains(text(),'No Records Found')]");

    public PimPage() {
        super();
    }

    public void clickAdd() {
        click(addButton);
    }

    public void enterEmployeeName(String name) {
        sendKeys(employeeNameField, name);
    }

    public void enterEmployeeId(String id) {
        sendKeys(employeeIdField, id);
    }

    public void searchEmployee() {
        click(searchButton);
    }

    public void resetSearch() {
        click(resetButton);
    }

    public boolean isNoRecordsMessageDisplayed() {
        return isDisplayed(noRecordsMessage);
    }

    public boolean isEmployeeListDisplayed() {
        return isDisplayed(employeeListHeader);
    }
}

