package test.Selenium;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ismethod {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        Thread.sleep(5000);

        WebElement Login = driver.findElement(By.xpath("(//span[@class='v1zwn28'])[1]"));
        Login.click();
        Thread.sleep(2000);

        WebElement Username = driver.findElement(By.xpath("//input[@class='jwCbxy']"));
        WebElement LoginButton = driver.findElement(By.xpath("//button[@class='xqOMQN Zu_V0Z FFO0ui B_SLby']"));

        boolean result = LoginButton.isEnabled();
        System.out.println("Before typing: " + result);

        if (result == false)
        {
            Username.sendKeys("9403494939");
        }
        Thread.sleep(2000);

        LoginButton = driver.findElement(By.xpath("//button[contains(@class,'xqOMQN')]"));
        System.out.println("After typing: " + LoginButton.isEnabled());

    }
}