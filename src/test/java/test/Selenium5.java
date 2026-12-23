package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Selenium5 {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/?hl=en");
        Thread.sleep(5000);

        WebElement username = driver.findElement(By.cssSelector("input[name='email']"));
        WebElement password = driver.findElement(By.cssSelector("input[name='pass']"));
        WebElement LoginButton = driver.findElement(By.xpath("//div[@aria-label='Log In']"));
        WebElement LoginButton1 = driver.findElement(By.xpath("//div[@aria-label='Log In']/div"));
        WebElement LoginButton2 = driver.findElement(By.xpath("div[@aria-label='Log In']/div/div"));
        WebElement LoginButton3 = driver.findElement(By.xpath("div[@aria-label='Log In']/div/div/div[1]"));
        WebElement LoginButton4 = driver.findElement(By.xpath("//div[@aria-label='Log In']/div/div/div/span"));


        boolean result = LoginButton.isEnabled();
        System.out.println(result);

         result = LoginButton1.isEnabled();
        System.out.println(result);

        result = LoginButton2.isEnabled();
        System.out.println(result);

        result = LoginButton3.isEnabled();
        System.out.println(result);

        result = LoginButton4.isEnabled();
        System.out.println(result);

Thread.sleep(5000);
        System.out.println(result);


        if (result == false)
        {
            username.sendKeys("dfknfdfd");
            password.sendKeys("kfndfkfikf");
        }
        Thread.sleep(5000);
        result = LoginButton.isEnabled();
        System.out.println(result);

        if (result == true)
        {
            LoginButton.click();
        }

    }
}
