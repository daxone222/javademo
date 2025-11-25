package org.example.frontend.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InventoryPage extends BasePage {

    @FindBy(className = "app_logo")
    private WebElement appLogo;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(css = ".inventory_item:first-child .btn_inventory")
    private WebElement firstItemAddToCartButton;

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isInventoryPageDisplayed() {
        return isElementDisplayed(appLogo) &&
                getCurrentUrl().contains("/inventory.html");
    }

    public String getPageTitleText() {
        return getText(pageTitle);
    }
}
