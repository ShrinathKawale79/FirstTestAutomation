package test.Wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Implicit1 {


    public static void main(String[] args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.instagram.com/");
        driver.manage().window().maximize();


        WebElement Username = driver.findElement(By.xpath("//input[@name='email']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Username.sendKeys("9403494939");


        WebElement Password = driver.findElement(By.xpath("//input[@name='pass']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Password.sendKeys("Rashmika@123");

        WebElement Login = driver.findElement(By.xpath("//div[@aria-label='Log In']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Login.click();




    }
}
