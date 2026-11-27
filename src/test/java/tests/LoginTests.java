package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountDashboardPage;
import pages.LoginPage;
import utilities.UserHelper;

@Feature("User Login")
public class LoginTests extends BaseTest {

    @Test(description = "TC04 - Login successfully with valid credentials")
    @Description("A registered user logs in and is redirected to the account dashboard.")
    public void loginWithValidCredentials() {
        // Test data - create a new user first
        String email = new UserHelper(driver, testData, baseUrl).createRegisteredUser();
        String password = testData.get("user.password");
        String firstName = testData.get("user.firstName");
        String lastName = testData.get("user.lastName");

        // Steps
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login(email, password);

        // Assertions
        AccountDashboardPage dashboard = new AccountDashboardPage(driver);
        Assert.assertEquals(dashboard.getPageTitle(), testData.get("title.dashboard"));
        Assert.assertEquals(dashboard.getHelloMessage(), testData.get("message.welcome", firstName, lastName));
        Assert.assertTrue(dashboard.getCurrentUrl().contains("customer/account"), "User should be on the account page");
    }

    @Test(description = "TC05 - Login is rejected with invalid credentials")
    @Description("Logging in with an unregistered email and a wrong password shows an error message.")
    public void loginWithInvalidCredentials() {
        // Test data - email that was never registered and a wrong password
        String unregisteredEmail = new UserHelper(driver, testData, baseUrl).generateUniqueEmail();
        String wrongPassword = testData.get("invalid.password");

        // Steps
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login(unregisteredEmail, wrongPassword);

        // Assertions
        Assert.assertEquals(loginPage.getErrorMessage(), testData.get("message.invalidLogin"));
        Assert.assertTrue(loginPage.getCurrentUrl().contains("customer/account/login"), "User should stay on the login page");
    }
}
