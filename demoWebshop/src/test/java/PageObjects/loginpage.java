package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginpage 
{
    WebDriver driver;

    // Constructor
    public loginpage(WebDriver driver)
    {
        this.driver = driver;
    }

    // Locators
    By loginLink = By.linkText("Log in");
    By emailField = By.id("Email");
    By passwordField = By.id("Password");
    By loginButton = By.cssSelector("input[value='Log in']");

    // Actions

    public void clickLoginLink()
    {
        driver.findElement(loginLink).click();
    }

    public void enterEmail(String email)
    {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password)
    {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton()
    {
        driver.findElement(loginButton).click();
    }

    // Full login step
    public void login(String email, String password)
    {
        clickLoginLink();
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }
}