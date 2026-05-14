package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import Utilities.reportgenerator;
import PageObjects.registerpage;

public class tc3_verifyregisterpage extends reportgenerator
{
    @Test
    public void testRegister()
    {
        test = extent.startTest("Verify Register Page");

        WebDriver driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();

        registerpage register = new registerpage(driver);
        register.registerUser(
            "Abhishek",
            "Shukla",
            "testuser12345@gmail.com",
            "test123"
        );

        System.out.println("After Register Title: " + driver.getTitle());

        driver.quit();
    }
}