package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddEmployeePage extends BasePage {
    private void waitForLoaderToDisappear() {
        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        By.className("oxd-form-loader")
                )
        );
    }
        private final By firstNameField =
                By.name("firstName");

        private final By middleNameField =
                By.name("middleName");

        private final By lastNameField =
                By.name("lastName");

        private final By employeeIdField =
                By.xpath("//label[text()='Employee Id']/following::input[1]");

        private final By saveButton =
                By.xpath("//button[normalize-space()='Save']");

        private final By cancelButton =
                By.xpath("//button[normalize-space()='Cancel']");

        private final By personalDetailsHeader =
                By.xpath("//h6[normalize-space()='Personal Details']");

        public AddEmployeePage() {
            super();
        }

        public void enterFirstName(String firstName) {
            sendKeys(firstNameField, firstName);
        }

        public void enterMiddleName(String middleName) {
            sendKeys(middleNameField, middleName);
        }

        public void enterLastName(String lastName) {
            sendKeys(lastNameField, lastName);
        }

        public void enterEmployeeId(String employeeId) {
            sendKeys(employeeIdField, employeeId);
        }

        public void clickSave()
        {

            waitForLoaderToDisappear();  click(saveButton);
        }

        public void clickCancel() {
            click(cancelButton);
        }

        public void addEmployee(
                String firstName,
                String middleName,
                String lastName
        ) {
            enterFirstName(firstName);
            enterMiddleName(middleName);
            enterLastName(lastName);
            clickSave();
        }

        public boolean isPersonalDetailsDisplayed() {
            return isDisplayed(personalDetailsHeader);
        }



    }














