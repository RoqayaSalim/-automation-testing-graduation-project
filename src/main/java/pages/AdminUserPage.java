
package pages;

import org.openqa.selenium.By;

public class AdminUserPage extends BasePage {

    private final By addButton =
            By.xpath("//button[normalize-space()='Add']");

    private final By usernameField =
            By.xpath("//label[text()='Username']/following::input[1]");

    private final By passwordField =
            By.xpath("//label[text()='Password']/following::input[1]");

    private final By confirmPasswordField =
            By.xpath("//label[text()='Confirm Password']/following::input[1]");

    private final By saveButton =
            By.xpath("//button[normalize-space()='Save']");

    private final By cancelButton =
            By.xpath("//button[normalize-space()='Cancel']");

    private final By searchUsernameField =
            By.xpath("//label[text()='Username']/following::input[1]");

    private final By searchButton =
            By.xpath("//button[normalize-space()='Search']");

    private final By resetButton =
            By.xpath("//button[normalize-space()='Reset']");

    public AdminUserPage() {
        super();
    }

    public void clickAdd() {
        click(addButton);
    }

    public void enterUsername(String username) {
        sendKeys(usernameField, username);
    }

    public void enterPassword(String password) {
        sendKeys(passwordField, password);
    }

    public void enterConfirmPassword(String password) {
        sendKeys(confirmPasswordField, password);
    }

    public void clickSave() {
        click(saveButton);
    }

    public void clickCancel() {
        click(cancelButton);
    }

    public void searchByUsername(String username) {
        sendKeys(searchUsernameField, username);
        click(searchButton);
    }

    public void resetSearch() {
        click(resetButton);
    }
}

