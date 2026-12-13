
package pages;

import org.openqa.selenium.By;

public class DashboardPage extends BasePage {

    private final By dashboardHeader =
            By.cssSelector(".oxd-topbar-header-title");

    public DashboardPage() {
        super();
    }

    public String getDashboardTitle() {
        return getText(dashboardHeader);
    }

    public boolean isDashboardDisplayed() {
        return getDashboardTitle().equalsIgnoreCase("Dashboard");
    }

    public void waitForDashboard() {
        waitForUrl("/dashboard/index");
    }
}
