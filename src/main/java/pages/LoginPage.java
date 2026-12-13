
package pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    // Locators
    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By errorMessage = By.cssSelector(".oxd-alert-content-text");
    private final By requiredMessages = By.cssSelector(".oxd-input-field-error-message");

    // Constructor
    public LoginPage() {
        super();
    }

    // Actions
    public void enterUsername(String username) {
        sendKeys(usernameField, username);
    }

    public void enterPassword(String password) {
        sendKeys(passwordField, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // Validations
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isRequiredMessageDisplayed() {
        return isDisplayed(requiredMessages);
    }

    public boolean isUsernameFieldDisplayed() {
        return isDisplayed(usernameField);
    }

    public boolean isPasswordFieldDisplayed() {
        return isDisplayed(passwordField);
    }
}

