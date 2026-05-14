package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import static org.testng.Assert.assertEquals;

public class homepage 
{
    WebDriver driver;

    // Constructor
    public homepage(WebDriver driver)
    {
        this.driver = driver;
    }

    // Verify page title
    public void checkTitle(String expTitle)
    {
        String actTitle = driver.getTitle();
        assertEquals(actTitle, expTitle);
    }

    // Click on Books (valid menu item)
    public void clickBooks()
    {
        driver.findElement(By.linkText("Books")).click();
    }
}