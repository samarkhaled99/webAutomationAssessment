package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountDashboardPage;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductListPage;
import pages.ProductPage;
import utilities.UserHelper;

@Feature("Add Product from Accessories to Shopping Cart")
public class ShoppingCartTests extends BaseTest {

    @Test(description = "TC06 - Add Dorian shoes from Accessories > Shoes to the cart")
    @Description("Logged-in user sorts shoes by price, opens Dorian shoes, selects color and size and adds them to the cart.")
    public void addDorianShoesToCart() {
        // Test data - create a new user first
        String email = new UserHelper(driver, testData, baseUrl).createRegisteredUser();
        String password = testData.get("user.password");
        String sortOption = testData.get("product.sortBy");
        String productName = testData.get("product.name");
        String color = testData.get("product.color");
        String size = testData.get("product.size");

        // Step 1: Log in
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login(email, password);
        AccountDashboardPage dashboard = new AccountDashboardPage(driver);
        Assert.assertEquals(dashboard.getPageTitle(), testData.get("title.dashboard"), "User should be redirected to the account dashboard");

        // Step 2: Hover over Accessories
        HomePage homePage = new HomePage(driver);
        homePage.hoverOverAccessories();
        Assert.assertTrue(homePage.isAccessoriesDropdownDisplayed(), "Accessories dropdown should be displayed");

        // Step 3: Select Shoes
        ProductListPage shoesPage = homePage.selectShoes();
        Assert.assertEquals(shoesPage.getPageTitle(), testData.get("title.shoes"), "Shoes page header should be displayed");

        // Step 4: Sort by price, low to high
        shoesPage.sortBy(sortOption);
        Assert.assertEquals(shoesPage.getSelectedSortOption(), sortOption);
        Assert.assertTrue(shoesPage.isSortedByPriceAscending(),
                "Shoes should be sorted by price in ascending order, but prices were: " + shoesPage.getProductPrices());

        // Step 5: View the Dorian shoes details
        // product name shows in uppercase
        ProductPage productPage = shoesPage.openProduct(productName);
        Assert.assertEquals(productPage.getProductName(), productName.toUpperCase(), "Dorian shoes details page should open");

        // Step 6: Select color and size
        productPage.selectColor(color);
        productPage.selectSize(size);
        Assert.assertTrue(productPage.isColorSelected(color), "Selected color should be highlighted");
        Assert.assertTrue(productPage.isSizeSelected(size), "Selected size should be highlighted");

        // Step 7: Add to cart
        CartPage cartPage = productPage.addToCart();
        Assert.assertTrue(cartPage.getCurrentUrl().contains("checkout/cart"), "User should be redirected to the cart");
        Assert.assertEquals(cartPage.getSuccessMessage(), testData.get("message.addedToCart", productName));
        Assert.assertEquals(cartPage.getFirstItemName(), productName.toUpperCase());
        String options = cartPage.getFirstItemOptions();
        Assert.assertTrue(options.contains(color), "Cart item should have color " + color + " but options were: " + options);
        Assert.assertTrue(options.contains(size), "Cart item should have size " + size + " but options were: " + options);
    }
}
