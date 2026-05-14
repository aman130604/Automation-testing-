package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import Utilities.reportgenerator;
import PageObjects.loginpage;

public class tc2_verifyloginpage extends reportgenerator
{
    @Test
    public void testLogin()
    {
        test = extent.startTest("Verify Login Page");

        WebDriver driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();

        loginpage login = new loginpage(driver);
        login.login("testuser@gmail.com", "test123");

        System.out.println("After Login Title: " + driver.getTitle());

        driver.quit();
    }
}