package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get {

    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(5000);


        WebElement Usename = driver.findElement(By.cssSelector("input[name='username']"));
        Usename.sendKeys("Admin");
        Thread.sleep(2000);


        WebElement Password = driver.findElement(By.cssSelector("input[name='password']"));
        Password.sendKeys("admin123");
        Thread.sleep(2000);

        WebElement Login = driver.findElement(By.cssSelector("button[type='submit']"));
        Login.click();

        WebElement myinfo = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[6]"));
        myinfo.click();
        Thread.sleep(2000);
    }
}
