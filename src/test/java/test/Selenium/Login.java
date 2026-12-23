package test.Selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/");
        Thread.sleep(2000);

        WebElement Username = driver.findElement(By.xpath("//input[@name='email']"));
        Username.sendKeys("9403494939");
        WebElement Password = driver.findElement(By.xpath("//input[@name='pass']"));
        Password.sendKeys("Pass@123");
        Thread.sleep(5000);
        WebElement Login = driver.findElement(By.xpath("//div[@aria-label='Log In']"));


        System.out.println("Displayed:"+Login.isDisplayed());
        System.out.println("Enabled:"+Login.isEnabled());
        System.out.println("disabled:"+Login.getAttribute("aria-disabled"));
        Login.click();

    }
}
