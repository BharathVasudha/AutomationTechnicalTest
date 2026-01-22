package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

import java.util.List;

public class CartPage {

    WebDriver driver;
    WaitUtils wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    // ===== Elements =====

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> cartItemPrices;

    // ===== Element Actions =====

    private double parsePrice(WebElement priceElement) {
        String priceText = priceElement.getText().replace("$", "").trim();
        return Double.parseDouble(priceText);
    }

    // ===== Business Methods =====

    public boolean isPricePresent(double expectedPrice) {
        wait.waitForVisible(By.cssSelector(".cart_item"));

        for (WebElement priceEl : cartItemPrices) {
            double actual = parsePrice(priceEl);
            if (Double.compare(actual, expectedPrice) == 0) {
                return true;
            }
        }
        return false;
    }
}
