package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        Thread.sleep(5000);

        // Login popup often opens automatically. Click Login only if the field isn't visible yet.
        if (driver.findElements(By.xpath("//input[contains(@placeholder,'Mobile')]")).size() == 0) {
            WebElement Login = driver.findElement(By.xpath("//a[contains(.,'Login')] | //span[normalize-space()='Login']"));
            Login.click();
            Thread.sleep(2000);
        }

        WebElement Username = driver.findElement(By.xpath("//input[contains(@placeholder,'Mobile')]"));
        WebElement LoginButton = driver.findElement(By.xpath("//button[contains(.,'Request OTP') or contains(.,'CONTINUE') or contains(.,'Continue')]"));

        System.out.println("Before typing: " + LoginButton.isEnabled());

        Username.sendKeys("9403494939");
        Thread.sleep(2000);

        System.out.println("After typing: " + LoginButton.isEnabled());

    }
}




