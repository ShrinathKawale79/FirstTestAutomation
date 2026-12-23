package FoodApp;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Self {
    public static void main(String[] args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.foodking.dev/home");

        // one wait object used for all elements
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // TODO: change these values
        String email = "YOUR_EMAIL";
        String password = "YOUR_PASSWORD";
        String dishName = "YOUR_DISH_NAME";

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement Privarcy = driver.findElement(By.xpath("(//button[@type='button'])[9]"));
        Privarcy.click();


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement Branch = driver.findElement(By.xpath("//h3[text()='Mirpur-1 (main)']"));
        Branch.click();


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement SelectBranch = driver.findElement(By.xpath("(//button[@type='button'])[7]"));
        SelectBranch.click();

       Thread.sleep(7000);
        WebElement LoginBtn = driver.findElement(By.xpath("(//a[@href='/login'])[1]"));
        LoginBtn.click();









    }
}