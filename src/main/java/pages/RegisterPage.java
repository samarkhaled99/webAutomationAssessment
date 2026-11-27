package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Create an Account page
 */
public class RegisterPage extends BasePage {

    private static final By FIRST_NAME = By.id("firstname");
    private static final By LAST_NAME = By.id("lastname");
    private static final By EMAIL = By.id("email_address");
    private static final By PASSWORD = By.id("password");
    private static final By CONFIRM_PASSWORD = By.id("confirmation");
    private static final By REGISTER_BUTTON = By.cssSelector("button[title='Register']");

    private static final By FIRST_NAME_ERROR = By.id("advice-required-entry-firstname");
    private static final By LAST_NAME_ERROR = By.id("advice-required-entry-lastname");
    private static final By EMAIL_ERROR = By.id("advice-required-entry-email_address");
    private static final By PASSWORD_ERROR = By.id("advice-required-entry-password");
    private static final By CONFIRM_PASSWORD_ERROR = By.id("advice-required-entry-confirmation");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open the registration page")
    public RegisterPage open(String baseUrl) {
        driver.get(baseUrl + "customer/account/create/");
        return this;
    }

    @Step("Fill the registration form with email: {email}")
    public RegisterPage fillForm(String firstName, String lastName, String email, String password, String confirmPassword) {
        type(FIRST_NAME, firstName);
        type(LAST_NAME, lastName);
        type(EMAIL, email);
        type(PASSWORD, password);
        type(CONFIRM_PASSWORD, confirmPassword);
        return this;
    }

    @Step("Click Register")
    public void clickRegister() {
        click(REGISTER_BUTTON);
    }

    @Step("Register a new user with email: {email}")
    public AccountDashboardPage registerUser(String firstName, String lastName, String email, String password) {
        fillForm(firstName, lastName, email, password, password);
        clickAndWaitForNewPage(REGISTER_BUTTON);
        return new AccountDashboardPage(driver);
    }

    public String getFirstNameError() {
        return getText(FIRST_NAME_ERROR);
    }

    public String getLastNameError() {
        return getText(LAST_NAME_ERROR);
    }

    public String getEmailError() {
        return getText(EMAIL_ERROR);
    }

    public String getPasswordError() {
        return getText(PASSWORD_ERROR);
    }

    public String getConfirmPasswordError() {
        return getText(CONFIRM_PASSWORD_ERROR);
    }

    /** browser validation message of the email field (it's type="email") */
    public String getEmailValidationMessage() {
        return waitForVisible(EMAIL).getDomProperty("validationMessage");
    }

    /** browser moves focus to the wrong field when it blocks the submit */
    public boolean isEmailFieldFocused() {
        return waitForVisible(EMAIL).equals(driver.switchTo().activeElement());
    }
}
