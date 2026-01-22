package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

import java.util.List;

public class ProductsPage {

    WebDriver driver;
    WaitUtils wait;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    // ===== Elements =====

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> productPrices;

    @FindBy(css = "button.btn_inventory")
    private List<WebElement> addToCartButtons;

    @FindBy(css = ".shopping_cart_link")
    private WebElement cartIcon;

    // ===== Element Actions =====

    private double getPriceValue(WebElement priceElement) {
        String priceText = priceElement.getText().replace("$", "").trim();
        return Double.parseDouble(priceText);
    }

    private void clickCartIcon() {
        wait.waitForClickable(By.cssSelector(".shopping_cart_link"));
        cartIcon.click();
    }

    // ===== Business Methods =====

    public void printAllProductPrices() {
        wait.waitForVisible(By.cssSelector(".inventory_item_price"));

        System.out.println("----- Product Prices -----");
        for (WebElement price : productPrices) {
            System.out.println(price.getText());
        }
    }

    // returns highest price for verification
    public double addHighestPricedItemToCart() {

        wait.waitForVisible(By.cssSelector(".inventory_item_price"));
        wait.waitForVisible(By.cssSelector("button.btn_inventory"));

        if (productPrices.size() == 0 || addToCartButtons.size() == 0) {
            throw new RuntimeException("Prices or buttons not found on Products page.");
        }

        if (productPrices.size() != addToCartButtons.size()) {
            throw new RuntimeException("Mismatch: Prices=" + productPrices.size()
                    + ", Buttons=" + addToCartButtons.size());
        }

        double highestPrice = Double.MIN_VALUE;
        int highestIndex = -1;

        System.out.println("----- Evaluating Prices -----");

        for (int i = 0; i < productPrices.size(); i++) {
            double price = getPriceValue(productPrices.get(i));
            System.out.println("Index " + i + " -> " + productPrices.get(i).getText());

            if (price > highestPrice) {
                highestPrice = price;
                highestIndex = i;
            }
        }

        if (highestIndex == -1) {
            throw new RuntimeException("Could not find highest priced item.");
        }

        System.out.println("✅ Highest price is $" + highestPrice + " at index " + highestIndex);

        addToCartButtons.get(highestIndex).click();

        return highestPrice;
    }

    public void openCart() {
        clickCartIcon();
    }
}
