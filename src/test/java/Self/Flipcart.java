package Self;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipcart {
    public static void main(String[] args) throws InterruptedException{

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        Thread.sleep(2000);



        WebElement Search = driver.findElement(By.cssSelector("input[class='nw1UBF v1zwn26']"));
        Search.sendKeys("Mobiles");
        Search.click();
        Thread.sleep(2000);







    }
}
