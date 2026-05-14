package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class searchpage 
{
    WebDriver driver;

    // Constructor
    public searchpage(WebDriver driver)
    {
        this.driver = driver;
    }

    // Locators
    By searchBox = By.id("small-searchterms");
    By searchButton = By.cssSelector("input[value='Search']");

    // Actions

    public void enterSearchText(String product)
    {
        driver.findElement(searchBox).sendKeys(product);
    }

    public void clickSearchButton()
    {
        driver.findElement(searchButton).click();
    }

    // Full Search Flow
    public void searchProduct(String product)
    {
        enterSearchText(product);
        clickSearchButton();
    }
}