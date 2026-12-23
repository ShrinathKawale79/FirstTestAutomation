package Amazone;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Project {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");


        Thread.sleep(5000);
        WebElement loginBtn = driver.findElement(By.xpath("(//span[text()='Sign in'])[2]"));
        loginBtn.click();

        Thread.sleep(5000);
        WebElement username = driver.findElement(By.xpath("//input[@id='ap_email_login']"));
        username.sendKeys("9403494939");










    }

}
