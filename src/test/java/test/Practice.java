package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(5000);

        WebElement Username = driver.findElement(By.cssSelector("input[name='username']"));
        Username.sendKeys("Admin");

        WebElement Password = driver.findElement(By.cssSelector("input[name='password']"));
        Password.sendKeys("admin123");

        WebElement LoginButtun = driver.findElement(By.cssSelector("button[type='submit']"));
        LoginButtun.click();
        Thread.sleep(5000);


        WebElement Myinfo = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[6]"));
        Myinfo.click();//
        Thread.sleep(5000);

        WebElement RadioButtun_Men = driver.findElement(By.xpath("(//input[@type='radio'])[1]"));
        //RadioButtun_Men.click();

        boolean result = RadioButtun_Men.isSelected();

        if (result==true)
        {
            System.out.println("Buttun selected");
            System.out.println("Pass test");
        }
        else
        {
            System.out.println("Test fail");
        }
Thread.sleep(5000);

        WebElement Admin = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[1]"));
Admin.click();


        WebElement Admin_Checkbox = driver.findElement(By.xpath("(//input[@type='checkbox'])[6]"));
        //Admin_Checkbox.click();

result=Admin_Checkbox.isSelected();

if (result==true)
{
    System.out.println("it is already selected");
    System.out.println("test done");
}
else
{
    Admin_Checkbox.click();
}

result=Admin_Checkbox.isSelected();
        Thread.sleep(5000);

        if (!result==true)
        {
            Admin_Checkbox.click();
        }

        Thread.sleep(5000);



    }
}
