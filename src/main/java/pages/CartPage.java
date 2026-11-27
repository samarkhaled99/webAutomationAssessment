package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Shopping cart page
 */
public class CartPage extends BasePage {

    private static final By CART_ITEM_NAMES = By.cssSelector("#shopping-cart-table h2.product-name a");
    private static final By CART_ITEM_OPTIONS = By.cssSelector("#shopping-cart-table dl.item-options");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getFirstItemName() {
        return getText(CART_ITEM_NAMES);
    }

    /** color and size text of the first cart item */
    public String getFirstItemOptions() {
        return getText(CART_ITEM_OPTIONS);
    }
}
