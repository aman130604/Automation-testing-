package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import Utilities.reportgenerator;
import PageObjects.productpage;

public class tc5_verifyproductpage extends reportgenerator
{
    @Test
    public void testProduct()
    {
        test = extent.startTest("Verify Product Page");

        WebDriver driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();

        productpage product = new productpage(driver);
        product.clickComputers();

        System.out.println("After Click Title: " + driver.getTitle());

        driver.quit();
    }
}