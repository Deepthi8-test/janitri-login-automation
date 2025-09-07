package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By userIdInput   = By.cssSelector("input[name='email'], input[name='username'], input[type='email']");
    private final By passwordInput = By.cssSelector("input[name='password'], input[type='password']");
    private final By loginButton   = By.xpath("//button[@type='submit' or contains(., 'Login') or contains(text(),'Login')]");
    private final By eyeIcon       = By.cssSelector("button[aria-label*='visibility' i], button[aria-label*='toggle' i]");
    private final By errorMessage  = By.cssSelector("[role='alert'], .MuiAlert-message, .error, .Toastify__toast-body");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Actions
    public void enterUserId(String userId) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(userIdInput));
        e.clear();
        e.sendKeys(userId);
    }

    public void enterPassword(String password) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        e.clear();
        e.sendKeys(password);
    }

    public void clickLogin() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        btn.click();
    }

    public boolean isLoginButtonEnabled() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton));
        String disabled = btn.getAttribute("disabled");
        return btn.isEnabled() && (disabled == null || disabled.equalsIgnoreCase("false"));
    }

    public boolean isPasswordMasked() {
        WebElement pwd = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        return "password".equalsIgnoreCase(pwd.getAttribute("type"));
    }

    public void togglePasswordVisibility() {
        WebElement eye = wait.until(ExpectedConditions.elementToBeClickable(eyeIcon));
        eye.click();
    }

    public String getErrorMessageText() {
        try {
            WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
            return e.getText().trim();
        } catch (Exception ex) {
            return "";
        }
    }

    // Assignment helper methods
    public boolean testLoginButtonDisabledWhenFieldAreEmpty() {
        enterUserId("");
        enterPassword("");
        return !isLoginButtonEnabled();
    }

    public boolean testPasswordMaskedbutton() {
        return isPasswordMasked();
    }

    public String testInvalidLoginShowErrorMsg(String user, String pass) {
        enterUserId(user);
        enterPassword(pass);
        clickLogin();
        return getErrorMessageText();
    }
}
