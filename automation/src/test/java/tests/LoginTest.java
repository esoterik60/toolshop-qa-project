package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.AccountPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(description = "TC-001 valid customer login lands on My account")
    public void validCustomerCanLogin() {
        LoginPage loginPage = openLoginPage();
        loginPage.loginAs(CUSTOMER_EMAIL, CUSTOMER_PASSWORD);

        Assert.assertTrue(loginPage.currentUrl().endsWith("/account"),
                "Expected /account after login but was " + loginPage.currentUrl());
        Assert.assertEquals(new AccountPage(driver).pageTitle(), "My account", "Account page title mismatch");
    }

    @Test(description = "TC-002 wrong password is rejected with an error message")
    public void wrongPasswordIsRejected() {
        LoginPage loginPage = openLoginPage();
        String error = loginPage.submitInvalidLogin(CUSTOMER_EMAIL, "wrong_password");

        Assert.assertEquals(error, "Invalid email or password", "Unexpected error text");
        Assert.assertTrue(loginPage.currentUrl().contains("/auth/login"), "User must stay on the login page");
    }

    @Test(description = "TC-003 password field is masked and the recovery links are shown")
    public void loginFormKeepsPasswordMasked() {
        LoginPage loginPage = openLoginPage();

        Assert.assertEquals(loginPage.passwordFieldType(), "password", "Password field must not expose text");
        Assert.assertTrue(loginPage.isRegisterLinkDisplayed(), "Register link should be shown");
        Assert.assertTrue(loginPage.isForgotPasswordLinkDisplayed(), "Forgot password link should be shown");
    }
}
