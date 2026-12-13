
package pages;

import org.openqa.selenium.By;

import java.util.ArrayList;

public class Footer extends BasePage {

    private final By footerLink =
            By.cssSelector(".oxd-layout-footer a");

    private final By footerText =
            By.cssSelector(".oxd-layout-footer p");

    public Footer() {
        super();
    }

    public String getFooterText() {
        return getText(footerText);
    }

    public void clickFooterLink() {
        click(footerLink);
    }

    public void switchToNewTab() {

        String currentWindow = driver.getWindowHandle();

        wait.until(
                d -> d.getWindowHandles().size() > 1
        );

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(currentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

