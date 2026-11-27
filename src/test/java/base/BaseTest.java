package base;

import io.qameta.allure.Allure;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;
import utilities.DriverFactory;
import utilities.ExcelReader;
import utilities.PropertyReader;

import java.io.ByteArrayInputStream;

/**
 * Parent class for all tests: new browser before each test, close it after.
 */
public class BaseTest {

    protected WebDriver driver;
    protected PropertyReader config = new PropertyReader("config.properties");
    protected ExcelReader testData = new ExcelReader("testdata.xlsx");
    protected String baseUrl = config.get("baseUrl");

    @BeforeMethod
    public void setUp() {
        boolean headless = Boolean.parseBoolean(config.get("headless"));
        driver = DriverFactory.createDriver(config.get("browser"), headless);
        driver.manage().window().setSize(new Dimension(1920, 1080));
        driver.get(baseUrl);
        // close the cookie popup once, the choice is saved in a cookie after that
        new HomePage(driver).closePrivacyPopupIfDisplayed();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver == null) {
            return;
        }
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Screenshot on failure", "image/png", new ByteArrayInputStream(screenshot), "png");
            }
        } finally {
            // close the browser even if the screenshot fails
            driver.quit();
        }
    }
}
