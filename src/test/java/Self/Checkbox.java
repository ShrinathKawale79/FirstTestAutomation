package Self;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox {


    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(2000);

        WebElement Username = driver.findElement(By.cssSelector("input[name='username']"));
        Username.sendKeys("Admin");

        WebElement Password = driver.findElement(By.cssSelector("input[name='password']"));
        Password.sendKeys("admin123");

        WebElement Login = driver.findElement(By.cssSelector("button[type='submit']"));
        Login.click();
        Thread.sleep(2000);


        WebElement Myinfo = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[6]"));
        Myinfo.click();
        Thread.sleep(2000);






    }
}
