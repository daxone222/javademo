package org.example.frontend.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    // Page Locators using PageFactory
    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(className = "login_logo")
    private WebElement loginLogo;

    @FindBy(css = ".bot_column")
    private WebElement botImage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Page Methods/Actions
    public void enterUsername(String username) {
        type(usernameInput, username);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    // Business Logic Methods
    public InventoryPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new InventoryPage(driver);
    }

    public void loginWithInvalidCredentials(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // Verification Methods
    public boolean isLoginPageDisplayed() {
        return isElementDisplayed(loginLogo) &&
                isElementDisplayed(usernameInput) &&
                isElementDisplayed(passwordInput);
    }

    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessage);
    }

    public String getErrorMessageText() {
        return getText(errorMessage);
    }

    public String getUsernamePlaceholder() {
        return usernameInput.getAttribute("placeholder");
    }

    public String getPasswordPlaceholder() {
        return passwordInput.getAttribute("placeholder");
    }

    public boolean isLoginButtonEnabled() {
        return loginButton.isEnabled();
    }

    // Navigation Methods
    public void navigateTo(String url) {
        driver.get(url);
    }
}