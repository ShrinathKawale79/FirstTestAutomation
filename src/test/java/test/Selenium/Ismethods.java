package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ismethods {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(5000);

        WebElement Username = driver.findElement(By.cssSelector("input[name='username']"));
        Username.sendKeys("Admin");
        Thread.sleep(2000);
        WebElement Password = driver.findElement(By.cssSelector("input[name='password']"));
        Password.sendKeys("admin123");
        Thread.sleep(2000);
        WebElement Login = driver.findElement(By.cssSelector("button[type='submit']"));
        Login.click();
        Thread.sleep(5000);

WebElement myinfo = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[6]"));
myinfo.click();
Thread.sleep(2000);

        WebElement Radiofemale = driver.findElement(By.xpath("(//input[@type='radio'])[2]"));
        boolean result = Radiofemale.isSelected();

        if (result=true)
        {
            System.out.println("female buttun selected");
        }
        else
        {
            System.out.println("Test pass");
        }
        Thread.sleep(2000);

        WebElement Radiomale = driver.findElement(By.xpath("(//input[@type='radio'])[1]"));
         result = Radiomale.isSelected();

         if (result=false)
         {
             System.out.println("male buttun not selected");
         }
         else
         {
             System.out.println("Test fail");
         }
Thread.sleep(5000);




    }

}
