package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Shared actions for all pages
 * Each one waits for the element first
 */
public class BasePage {

    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    private static final By PAGE_TITLE = By.cssSelector("div.page-title h1");
    private static final By SUCCESS_MESSAGE = By.cssSelector("li.success-msg span");
    private static final By ERROR_MESSAGE = By.cssSelector("li.error-msg span");

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        // the orange banner at the bottom can cover elements, so scroll to the middle first
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        element.click();
    }

    // for buttons that submit a form and reload the page: wait until the old page is gone
    protected void clickAndWaitForNewPage(By locator) {
        WebElement element = waitForVisible(locator);
        click(locator);
        wait.until(ExpectedConditions.stalenessOf(element));
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    protected void hover(By locator) {
        new Actions(driver).moveToElement(waitForVisible(locator)).perform();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    // titles come back in uppercase because of the site's CSS
    public String getPageTitle() {
        return getText(PAGE_TITLE);
    }

    public String getSuccessMessage() {
        return getText(SUCCESS_MESSAGE);
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
