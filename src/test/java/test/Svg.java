package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Svg {
    public static void main(String[] args)throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");


        WebElement Location = driver.findElement(By.xpath("((//div[@class='OmE16y'])[5]//*[name()='svg'])[1]"));
        Thread.sleep(10000);
        Location.click();


    }
}
