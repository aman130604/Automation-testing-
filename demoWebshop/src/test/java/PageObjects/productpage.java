package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class productpage 
{
    WebDriver driver;

    // Constructor
    public productpage(WebDriver driver)
    {
        this.driver = driver;
    }

    // Locator
    By computersLink = By.linkText("Computers");

    // Action
    public void clickComputers()
    {
        driver.findElement(computersLink).click();
    }
}