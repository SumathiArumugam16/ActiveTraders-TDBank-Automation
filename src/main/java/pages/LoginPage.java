package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driver.DriverFactory;

public class LoginPage {
  WebDriver driver = DriverFactory.initDriver();

    public void openWebsite()
    {
        driver.get("https://demo.guru99.com/test/login.html");
    }
public void credentials(String username, String password)
{
    driver.findElement(By.id("email")).sendKeys(username);
    driver.findElement(By.id("passwd")).sendKeys(password);
    driver.findElement(By.id("SubmitLogin")).click();
}
public void dashboardPage()
{
    System.out.println("User should be redirected to the dashboard page...");
}
}
