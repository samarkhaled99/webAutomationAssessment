package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountDashboardPage extends BasePage {

    private static final By HELLO_MESSAGE = By.cssSelector("div.welcome-msg p.hello strong");

    public AccountDashboardPage(WebDriver driver) {
        super(driver);
    }

    public String getHelloMessage() {
        return getText(HELLO_MESSAGE);
    }

    @Step("Log out")
    public void logout(String baseUrl) {
        driver.get(baseUrl + "customer/account/logout/");
        wait.until(ExpectedConditions.urlContains("logoutSuccess"));
    }
}
