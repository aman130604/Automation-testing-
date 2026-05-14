package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import Utilities.reportgenerator;
import PageObjects.searchpage;

public class tc4_verifysearchpage extends reportgenerator
{
    @Test
    public void testSearch()
    {
        test = extent.startTest("Verify Search Page");

        WebDriver driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();

        searchpage search = new searchpage(driver);
        search.searchProduct("laptop");

        System.out.println("After Search Title: " + driver.getTitle());

        driver.quit();
    }
}