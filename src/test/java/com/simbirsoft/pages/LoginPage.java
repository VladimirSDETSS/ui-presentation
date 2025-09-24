package com.simbirsoft.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

    @FindBy(css = "[data-test='username']")
    private WebElement usernameInput;

    @FindBy(css = "[data-test='password']")
    private WebElement passwordInput;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(css = "[data-test='login-button']")
    private WebElement loginButton;


    public LoginPage(WebDriver driver, WebDriverWait waiter) {
        super(driver, waiter);
        PageFactory.initElements(driver, this);
    }

    public LoginPage sendLogin(String login) {
        usernameInput.sendKeys(login);
        return this;
    }

    public LoginPage sendPassword(String password) {
        passwordInput.sendKeys(password);
        return this;
    }

    public LoginPage clickLoginButton() {
        loginButton.click();
        return this;
    }

    public String getErrorMessage() {
        waiter.until(d->errorMessage.isDisplayed());
        return errorMessage.getText();
    }
}
