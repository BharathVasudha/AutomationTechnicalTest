package stepdefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.DriverManager;

public class SauceSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;

    // store highest price for verification in cart
    private double highestPriceSelected;

    @Given("user is on the SauceDemo login page")
    public void user_is_on_the_sauce_demo_login_page() {
        driver = DriverManager.getDriver();

        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);

        driver.get(DriverManager.getBaseUrl());
    }

    @When("user logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() {
        loginPage.login(DriverManager.getUsername(), DriverManager.getPassword());
    }

    @When("user prints all product prices")
    public void user_prints_all_product_prices() {
        productsPage.printAllProductPrices();
    }

    @When("user selects the highest priced item and adds it to the cart")
    public void user_selects_the_highest_priced_item_and_adds_it_to_the_cart() {
        highestPriceSelected = productsPage.addHighestPricedItemToCart();
        productsPage.openCart();
    }

    @Then("user should be able to verify the item is added to the cart")
    public void user_should_be_able_to_verify_the_item_is_added_to_the_cart() {
        Assert.assertTrue(
                "Highest price item not found in cart. Expected: $" + highestPriceSelected,
                cartPage.isPricePresent(highestPriceSelected)
        );
    }
}
