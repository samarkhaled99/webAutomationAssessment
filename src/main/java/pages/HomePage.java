package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Home page and the top menu
 */
public class HomePage extends BasePage {


    private static final By ACCESSORIES_MENU = By.xpath("//a[contains(@class,'level0') and text()='Accessories']");
    private static final By ACCESSORIES_DROPDOWN = By.xpath("//a[contains(@class,'level0') and text()='Accessories']/following-sibling::ul");
    private static final By SHOES_SUBMENU = By.linkText("Shoes");

    // cookie popup - shows up in some countries a second after the page loads and can block the menu
    private static final By PRIVACY_POPUP_SUBMIT = By.id("consent_prompt_submit");
    private static final By PRIVACY_OPT_OUT = By.cssSelector("label[for='privacy_pref_optout']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Close the cookie popup if it is displayed")
    public HomePage closePrivacyPopupIfDisplayed() {
        // only wait 5 seconds here because the popup doesn't always show up
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOfElementLocated(PRIVACY_POPUP_SUBMIT));
        } catch (TimeoutException e) {
            return this; // no popup
        }
        click(PRIVACY_OPT_OUT);
        click(PRIVACY_POPUP_SUBMIT);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(PRIVACY_POPUP_SUBMIT));
        return this;
    }


    @Step("Hover over the Accessories menu")
    public HomePage hoverOverAccessories() {
        try {
            wait.until(d -> {
                if (d.findElement(ACCESSORIES_DROPDOWN).isDisplayed()) {
                    return true;
                }
                hover(ACCESSORIES_MENU);
                return false;
            });
        } catch (TimeoutException e) {
        }
        return this;
    }

    public boolean isAccessoriesDropdownDisplayed() {
        return isDisplayed(ACCESSORIES_DROPDOWN);
    }

    @Step("Select the Shoes subcategory")
    public ProductListPage selectShoes() {
        hoverOverAccessories(); // in case the menu closed
        click(SHOES_SUBMENU);
        wait.until(ExpectedConditions.urlContains("/accessories/shoes"));
        return new ProductListPage(driver);
    }
}
