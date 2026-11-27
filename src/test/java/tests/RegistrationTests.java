package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountDashboardPage;
import pages.RegisterPage;
import utilities.UserHelper;

@Feature("User Registration")
public class RegistrationTests extends BaseTest {

    @Test(description = "TC01 - Register successfully with valid data")
    @Description("A new user registers with valid data and lands on the account dashboard.")
    public void registerWithValidData() {
        // Test data
        String firstName = testData.get("user.firstName");
        String lastName = testData.get("user.lastName");
        String email = new UserHelper(driver, testData, baseUrl).generateUniqueEmail();
        String password = testData.get("user.password");

        // Steps
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        AccountDashboardPage dashboard = registerPage.registerUser(firstName, lastName, email, password);

        // Assertions
        Assert.assertEquals(dashboard.getSuccessMessage(), testData.get("message.registrationSuccess"));
        Assert.assertEquals(dashboard.getPageTitle(), testData.get("title.dashboard"));
        Assert.assertEquals(dashboard.getHelloMessage(), testData.get("message.welcome", firstName, lastName));
    }

    @Test(description = "TC02 - Registration shows required field errors when mandatory fields are empty")
    @Description("Submitting an empty registration form shows a required field error under every mandatory field.")
    public void registerWithMissingRequiredFields() {
        // Test data
        String expectedError = testData.get("message.requiredField");

        // Steps - click Register with an empty form
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        registerPage.clickRegister();

        // Assertions
        Assert.assertEquals(registerPage.getFirstNameError(), expectedError);
        Assert.assertEquals(registerPage.getLastNameError(), expectedError);
        Assert.assertEquals(registerPage.getEmailError(), expectedError);
        Assert.assertEquals(registerPage.getPasswordError(), expectedError);
        Assert.assertEquals(registerPage.getConfirmPasswordError(), expectedError);
        Assert.assertTrue(registerPage.getCurrentUrl().contains("customer/account/create"), "User should stay on the registration page");
    }

    @Test(description = "TC03 - Registration is rejected for an invalid email format")
    @Description("Registering with an email that has no @ is blocked and the user stays on the registration page.")
    public void registerWithInvalidEmailFormat() {
        // Test data
        String firstName = testData.get("user.firstName");
        String lastName = testData.get("user.lastName");
        String invalidEmail = testData.get("invalid.email");
        String password = testData.get("user.password");

        // Steps
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        registerPage.fillForm(firstName, lastName, invalidEmail, password, password);
        registerPage.clickRegister();

        // Assertions
        // focus moves to Email only if the browser really blocked the submit
        Assert.assertTrue(registerPage.isEmailFieldFocused(), "Browser validation should block the submit and focus the email field");
        Assert.assertFalse(registerPage.getEmailValidationMessage().isEmpty(), "An email validation message should be shown");
        Assert.assertTrue(registerPage.getCurrentUrl().contains("customer/account/create"), "User should stay on the registration page");
    }
}
