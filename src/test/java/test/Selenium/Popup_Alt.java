package test.Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Popup_Alt {

    public static void main(String[] args) throws InterruptedException {



        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/alerts");
        Thread.sleep(2000);

        WebElement Alert = driver.findElement(By.cssSelector("button#promtButton"));
        Alert.click();

       Alert alt = driver.switchTo().alert();

       alt.sendKeys("Shrinath");
       Thread.sleep(5000);
       alt.accept();
       Thread.sleep(2000);


    }
}
