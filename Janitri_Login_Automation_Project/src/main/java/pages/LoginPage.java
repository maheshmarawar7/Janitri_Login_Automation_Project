package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;

    private By userIdField = By.xpath("//input[@placeholder='Enter your User ID']");
    private By passwordField = By.xpath("//input[@placeholder='Enter your Password']");
    private By loginButton = By.xpath("//button[contains(text(),'Log In')]");
    private By eyeIcon = By.xpath("//button//*[name()='svg']");
    private By errorMsg = By.xpath("//*[contains(text(),'Invalid')] | //*[contains(text(),'required')] | //p[contains(text(),'')] ");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginButton).isEnabled();
    }

    public void enterUserId(String userId) {
        driver.findElement(userIdField).sendKeys(userId);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void togglePasswordVisibility() {
        driver.findElement(eyeIcon).click();
    }

    public boolean isPasswordMasked() {
        String type = driver.findElement(passwordField).getAttribute("type");
        return type.equals("password");
    }

    public String getErrorMessage() {
        try {
            return driver.findElement(errorMsg).getText();
        } catch (Exception e) {
            return "No error message found.";
        }
    }

    public boolean allPageElementsPresent() {
        return driver.findElement(userIdField).isDisplayed()
            && driver.findElement(passwordField).isDisplayed()
            && driver.findElement(loginButton).isDisplayed()
            && driver.findElement(eyeIcon).isDisplayed();
    }
}
