package Self;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Signup {


    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/account/login");
        Thread.sleep(5000);

        WebElement Username = driver.findElement(By.xpath("//input[@type='text']"));
        Username.sendKeys("9403494939");
        Thread.sleep(2000);

        WebElement SigupBtn = driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/div[2]/div[2]/div/div/div[1]/section/div[3]"));

        System.out.println("Displayed:" + SigupBtn.isDisplayed());
        Thread.sleep(5000);
        System.out.println("Enabled:" + SigupBtn.isEnabled());
        Thread.sleep(2000);
        System.out.println("disabled:" + SigupBtn.getAttribute("disabled"));
        Thread.sleep(5000);
        SigupBtn.click();

    }
}






