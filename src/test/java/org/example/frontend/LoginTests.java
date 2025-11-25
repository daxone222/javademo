package org.example.frontend;

import org.example.frontend.pages.InventoryPage;
import org.example.frontend.utils.ErrorMessages;
import org.example.frontend.utils.TestBase;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class LoginTests extends TestBase {

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        loginPage.navigateTo(getProperty("base.url"));
        assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page should be displayed");
        InventoryPage inventoryPage = loginPage.login(
                getProperty("valid.username"),
                getProperty("valid.password")
        );
        assertTrue(inventoryPage.isInventoryPageDisplayed(),
                "Inventory page should be displayed after successful login");
        assertEquals(inventoryPage.getPageTitleText(), "Products",
                "Page title should be 'PRODUCTS'");
    }

    @Test(priority = 2, description = "Verify login fails with invalid username")
    public void testLoginWithInvalidUsername() {
        loginPage.navigateTo(getProperty("base.url"));
        loginPage.loginWithInvalidCredentials(
                getProperty("invalid.username"),
                getProperty("valid.password")
        );
        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for invalid username");
        assertEquals(loginPage.getErrorMessageText(),
                ErrorMessages.USERNAME_PASSWORD_MISMATCH.getMessage(),
                "Error message text should match expected");
    }

    @Test(priority = 3, description = "Verify login fails with invalid password")
    public void testLoginWithInvalidPassword() {
        loginPage.navigateTo(getProperty("base.url"));
        loginPage.loginWithInvalidCredentials(
                getProperty("valid.username"),
                getProperty("invalid.password")
        );
        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for invalid password");
        assertEquals(loginPage.getErrorMessageText(),
                ErrorMessages.USERNAME_PASSWORD_MISMATCH.getMessage(),
                "Error message text should match expected");
    }

    @Test(priority = 4, description = "Verify login fails with locked out user")
    public void testLoginWithLockedOutUser() {
        loginPage.navigateTo(getProperty("base.url"));
        loginPage.loginWithInvalidCredentials(
                getProperty("locked.username"),
                getProperty("valid.password")
        );
        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for locked out user");
        assertEquals(loginPage.getErrorMessageText(),
                ErrorMessages.LOCKED_OUT_USER.getMessage(),
                "Error message text should match expected for locked user");
    }

    @Test(priority = 5, description = "Verify login fails with empty credentials")
    public void testLoginWithEmptyCredentials() {
        loginPage.navigateTo(getProperty("base.url"));
        loginPage.clickLogin(); // Click without entering credentials
        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for empty credentials");
        assertEquals(loginPage.getErrorMessageText(),
                ErrorMessages.USERNAME_REQUIRED.getMessage(),
                "Error message text should match expected for empty username");
    }

    @Test(priority = 6, description = "Verify login page elements are displayed correctly")
    public void testLoginPageElements() {
        loginPage.navigateTo(getProperty("base.url"));
        assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page should be displayed");
        assertEquals(loginPage.getUsernamePlaceholder(), "Username",
                "Username placeholder should be 'Username'");
        assertEquals(loginPage.getPasswordPlaceholder(), "Password",
                "Password placeholder should be 'Password'");
        assertFalse(loginPage.isLoginButtonEnabled(),
                "Login button should be enabled");
    }

}
