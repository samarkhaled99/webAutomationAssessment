package utilities;

import org.openqa.selenium.WebDriver;
import pages.RegisterPage;

/**
 * Helper to create test users
 */
public class UserHelper {

    private final WebDriver driver;
    private final ExcelReader testData;
    private final String baseUrl;

    public UserHelper(WebDriver driver, ExcelReader testData, String baseUrl) {
        this.driver = driver;
        this.testData = testData;
        this.baseUrl = baseUrl;
    }

    /** new email every time (timestamp), so we never get "email already exists" */
    public String generateUniqueEmail() {
        return testData.get("user.emailPrefix") + System.currentTimeMillis() + testData.get("user.emailDomain");
    }

    /** registers a new user and logs out, returns the email */
    public String createRegisteredUser() {
        String email = generateUniqueEmail();
        new RegisterPage(driver)
                .open(baseUrl)
                .registerUser(testData.get("user.firstName"), testData.get("user.lastName"), email, testData.get("user.password"))
                .logout(baseUrl);
        return email;
    }
}
