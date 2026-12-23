package test.Wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Implicit2 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");

        WebElement Username = driver.findElement(By.xpath("//input[@id='username']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Username.sendKeys("tomsmith");

        WebElement Password = driver.findElement(By.xpath("//input[@id='password']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Password.sendKeys("SuperSecretPassword!");

        WebElement Login = driver.findElement(By.xpath("//button[@type='submit']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Button state before entering values
        System.out.println("Enabled (before): " + Login.isEnabled());


        // Button state after entering values
        System.out.println("Displayed: " + Login.isDisplayed());
        System.out.println("Enabled (after): " + Login.isEnabled());
        System.out.println("disabled: " + Login.getDomAttribute("disabled"));

        Login.click();

    }
}