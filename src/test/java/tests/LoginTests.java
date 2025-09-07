package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test(description = "Attempt login with blank fields and verify login button is disabled")
    public void testBlankFields() {
        LoginPage page = new LoginPage(driver);
        Assert.assertTrue(page.testLoginButtonDisabledWhenFieldAreEmpty(),
                "Login button should be disabled when User ID and Password fields are empty");
    }

    @Test(description = "Validate password masking and toggle visibility")
    public void testPasswordMaskingToggle() {
        LoginPage page = new LoginPage(driver);
        Assert.assertTrue(page.testPasswordMaskedbutton(), "Password should be masked by default");

        page.togglePasswordVisibility();
        Assert.assertFalse(page.testPasswordMaskedbutton(), "Password should be visible after toggle");

        page.togglePasswordVisibility();
        Assert.assertTrue(page.testPasswordMaskedbutton(), "Password should be masked again");
    }

    @Test(description = "Enter random credentials and capture error message")
    public void testInvalidLoginShowsError() {
        LoginPage page = new LoginPage(driver);
        String err = page.testInvalidLoginShowErrorMsg("random.user@example.com", "WrongPass@123");
        System.out.println("Captured error: " + err);
        Assert.assertTrue(err != null && !err.isEmpty(),
                "An error message should display for invalid credentials");
    }
}
