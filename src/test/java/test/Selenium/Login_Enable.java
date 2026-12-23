package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Login_Enable {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");

        WebElement username = driver.findElement(By.xpath("//input[@name='email']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        username.sendKeys("9403494939");

        WebElement password = driver.findElement(By.xpath("//input[@name='pass']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        password.sendKeys("Pass@123");

        WebElement signBtn = driver.findElement(By.xpath("//div[@aria-label='Log in']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        signBtn.click();


        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
    }
}

