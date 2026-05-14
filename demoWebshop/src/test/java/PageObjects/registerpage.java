package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class registerpage 
{
    WebDriver driver;

    // Constructor
    public registerpage(WebDriver driver)
    {
        this.driver = driver;
    }

    // Locators
    By registerLink = By.linkText("Register");
    By genderMale = By.id("gender-male");
    By genderFemale = By.id("gender-female");
    By firstName = By.id("FirstName");
    By lastName = By.id("LastName");
    By email = By.id("Email");
    By password = By.id("Password");
    By confirmPassword = By.id("ConfirmPassword");
    By registerButton = By.id("register-button");

    // Actions

    public void clickRegisterLink()
    {
        driver.findElement(registerLink).click();
    }

    public void selectGenderMale()
    {
        driver.findElement(genderMale).click();
    }

    public void selectGenderFemale()
    {
        driver.findElement(genderFemale).click();
    }

    public void enterFirstName(String fname)
    {
        driver.findElement(firstName).sendKeys(fname);
    }

    public void enterLastName(String lname)
    {
        driver.findElement(lastName).sendKeys(lname);
    }

    public void enterEmail(String mail)
    {
        driver.findElement(email).sendKeys(mail);
    }

    public void enterPassword(String pass)
    {
        driver.findElement(password).sendKeys(pass);
    }

    public void enterConfirmPassword(String cpass)
    {
        driver.findElement(confirmPassword).sendKeys(cpass);
    }

    public void clickRegisterButton()
    {
        driver.findElement(registerButton).click();
    }

    // Full Register Flow
    public void registerUser(String fname, String lname, String mail, String pass)
    {
        clickRegisterLink();
        selectGenderMale(); // default
        enterFirstName(fname);
        enterLastName(lname);
        enterEmail(mail);
        enterPassword(pass);
        enterConfirmPassword(pass);
        clickRegisterButton();
    }
}