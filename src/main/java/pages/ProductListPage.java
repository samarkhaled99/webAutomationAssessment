package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Products list page (like Accessories > Shoes)
 */
public class ProductListPage extends BasePage {

    private static final By SORT_BY_DROPDOWN = By.cssSelector("div.sort-by select");
    private static final By PRODUCT_ITEMS = By.cssSelector("ul.products-grid li.item");
    private static final By ITEM_PRICE = By.cssSelector("div.price-box .price");

    public ProductListPage(WebDriver driver) {
        super(driver);
    }

    @Step("Sort products by {option} (ascending)")
    public ProductListPage sortBy(String option) {
        new Select(waitForVisible(SORT_BY_DROPDOWN)).selectByVisibleText(option);
        // page reloads after sorting, wait for the new url
        wait.until(ExpectedConditions.urlContains("order=" + option.toLowerCase()));
        return this;
    }

    public String getSelectedSortOption() {
        return new Select(waitForVisible(SORT_BY_DROPDOWN)).getFirstSelectedOption().getText().trim();
    }

    /** price of each product, same order as the page */
    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement item : wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(PRODUCT_ITEMS))) {
            List<WebElement> priceElements = item.findElements(ITEM_PRICE);
            // take the last price (if there's a sale, the last one is the sale price)
            String priceText = priceElements.get(priceElements.size() - 1).getText();
            prices.add(Double.parseDouble(priceText.replaceAll("[^0-9.]", "")));
        }
        return prices;
    }

    /** true if prices are low to high */
    public boolean isSortedByPriceAscending() {
        List<Double> prices = getProductPrices();
        // with fewer than 2 products the order can't be checked
        if (prices.size() < 2) {
            return false;
        }
        List<Double> sortedPrices = new ArrayList<>(prices);
        Collections.sort(sortedPrices);
        return prices.equals(sortedPrices);
    }

    @Step("Open product: {productName}")
    public ProductPage openProduct(String productName) {
        click(By.cssSelector("h2.product-name a[title=\"" + productName + "\"]"));
        return new ProductPage(driver);
    }
}
