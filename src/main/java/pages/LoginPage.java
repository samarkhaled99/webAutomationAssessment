package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Login page
 */
public class LoginPage extends BasePage {

    private static final By EMAIL = By.id("email");
    private static final By PASSWORD = By.id("pass");
    private static final By LOGIN_BUTTON = By.id("send2");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open the login page")
    public LoginPage open(String baseUrl) {
        driver.get(baseUrl + "customer/account/login/");
        return this;
    }

    @Step("Log in with email: {email}")
    public void login(String email, String password) {
        type(EMAIL, email);
        type(PASSWORD, password);
        // page always reloads after login (success or error)
        clickAndWaitForNewPage(LOGIN_BUTTON);
    }
}
