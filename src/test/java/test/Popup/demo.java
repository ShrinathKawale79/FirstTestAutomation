package test.Popup;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class demo {

    public static void main(String[] args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");



        WebElement Aleart = driver.findElement(By.xpath("//button[@onclick='jsPrompt()']"));
            Aleart.click();
            Thread.sleep(2000);


        Alert altPopup = driver.switchTo().alert();

        altPopup.sendKeys("Shrinath");
        Thread.sleep(10000);
        altPopup.accept();
        Thread.sleep(2000);









    }
}
