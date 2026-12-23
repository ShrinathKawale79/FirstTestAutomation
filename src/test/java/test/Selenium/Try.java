package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Try {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        Thread.sleep(3000);

        WebElement TextBox = driver.findElement(By.xpath("//input[@type='text']"));
        WebElement EnableButton = driver.findElement(By.xpath("//button[text()='Enable']"));

        System.out.println("Before: " + TextBox.isEnabled());   // false

        EnableButton.click();
        Thread.sleep(5000);

        System.out.println("After: " + TextBox.isEnabled());    // true
        TextBox.sendKeys("Hello");

    }
}