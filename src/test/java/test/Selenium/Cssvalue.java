package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.latest.log.Log;

public class Cssvalue {


    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(2000);

        WebElement Username = driver.findElement(By.cssSelector("input[name='username']"));
        Username.sendKeys("Admin");
        Thread.sleep(2000);

        WebElement Pasword = driver.findElement(By.cssSelector("input[name='password']"));
        Pasword.sendKeys("admin123");
        Thread.sleep(2000);

        WebElement Login = driver.findElement(By.cssSelector("button[type='submit']"));
        Login.click();
        Thread.sleep(2000);

        WebElement Myinfo = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[6]"));

        String colour = Myinfo.getCssValue("color");
        String Backgroundcolour = Myinfo.getCssValue("background-color");
        String border = Myinfo.getCssValue("border-bottom-right-radius");

        System.out.println(colour);
        System.out.println(Backgroundcolour);
        System.out.println(border);




    }
}
