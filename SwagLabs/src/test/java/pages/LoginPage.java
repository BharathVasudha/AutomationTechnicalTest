package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class LoginPage {

    WebDriver driver;
    WaitUtils wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    // ===== Elements =====

    @FindBy(id = "user-name")
    private WebElement txtUsername;

    @FindBy(id = "password")
    private WebElement txtPassword;

    @FindBy(id = "login-button")
    private WebElement btnLogin;

    // ===== Element Actions =====

    private void enterUsername(String username) {
        wait.waitForVisible(By.id("user-name"));
        txtUsername.clear();
        txtUsername.sendKeys(username);
    }

    private void enterPassword(String password) {
        wait.waitForVisible(By.id("password"));
        txtPassword.clear();
        txtPassword.sendKeys(password);
    }

    private void clickLogin() {
        wait.waitForClickable(By.id("login-button"));
        btnLogin.click();
    }

    // ===== Business Method =====

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
