package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import Utilities.reportgenerator;
import PageObjects.homepage;

public class tc1_verifyhomepage extends reportgenerator
{
    @Test
    public void testHomePage()
    {
        test = extent.startTest("Verify Home Page");

        WebDriver driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();

        homepage home = new homepage(driver);

        System.out.println("Homepage Title: " + driver.getTitle());

        driver.quit();
    }
}