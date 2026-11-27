package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Product page (color, size, add to cart)
 */
public class ProductPage extends BasePage {

    private static final By PRODUCT_NAME = By.cssSelector("div.product-name .h1");
    private static final By ADD_TO_CART_BUTTON = By.cssSelector("div.add-to-cart-buttons button.btn-cart");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(PRODUCT_NAME);
    }

    private By colorSwatch(String color) {
        return By.cssSelector("#configurable_swatch_color a[title='" + color + "']");
    }

    private By sizeSwatch(String size) {
        return By.cssSelector("#configurable_swatch_shoe_size a[title='" + size + "']");
    }

    @Step("Select color: {color}")
    public ProductPage selectColor(String color) {
        click(colorSwatch(color));
        return this;
    }

    @Step("Select size: {size}")
    public ProductPage selectSize(String size) {
        click(sizeSwatch(size));
        return this;
    }

    public boolean isColorSelected(String color) {
        return isSwatchSelected(colorSwatch(color));
    }

    public boolean isSizeSelected(String size) {
        return isSwatchSelected(sizeSwatch(size));
    }

    /** selected swatch has class "selected" on its parent li */
    private boolean isSwatchSelected(By swatch) {
        return waitForVisible(swatch).findElement(By.xpath("./parent::li")).getDomAttribute("class").contains("selected");
    }

    @Step("Click Add to Cart")
    public CartPage addToCart() {
        click(ADD_TO_CART_BUTTON);
        wait.until(ExpectedConditions.urlContains("checkout/cart"));
        return new CartPage(driver);
    }
}
