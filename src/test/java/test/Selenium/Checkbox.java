package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox {

    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);
        // WebElement - It's an interface used to perform the action on web-element present on the browser/application

        WebElement username = driver.findElement(By.cssSelector("input[name='username']"));
        username.sendKeys("Admin");

        WebElement password = driver.findElement(By.cssSelector("input[name='password']"));
        password.sendKeys("admin123");

        WebElement login = driver.findElement(By.cssSelector("button[type='submit']"));
        login.click();
        Thread.sleep(5000);

        WebElement adminPage = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[1]"));
        adminPage.click();
        Thread.sleep(5000);

        WebElement selectAdmin = driver.findElement(By.xpath("(//i[@class='oxd-icon bi-check oxd-checkbox-input-icon'])[3]"));
        // selectAdmin.click();

       boolean result = selectAdmin.isSelected(); // false

        if(result == true)
        {
            System.out.println("It is already selcted");
        }
        else
        {
            selectAdmin.click();
        }
        Thread.sleep(5000);





    }
}