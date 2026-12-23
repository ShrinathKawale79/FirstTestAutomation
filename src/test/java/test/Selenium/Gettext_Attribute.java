package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Gettext_Attribute {

    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);
        // WebElement - It's an interface used to perform the action on web-element present on the browser/application

        WebElement username = driver.findElement(By.cssSelector("input[name='username']"));
        username.sendKeys("Admin");

        WebElement password = driver.findElement(By.cssSelector("input[name='password']"));
        password.sendKeys("admin123");

        WebElement login = driver.findElement(By.cssSelector("button[type='submit']"));
        login.click();
        Thread.sleep(5000);


        WebElement Myinfo = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[6]"));
        Myinfo.click();
        WebElement Personal = driver.findElement(By.xpath("//a[contains(text(),'Personal')]"));
        Personal.click();
        String Text = Personal.getText();
        System.out.println(Text);
        Thread.sleep(2000);





    }
}