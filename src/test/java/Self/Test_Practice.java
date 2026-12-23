package Self;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test_Practice {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.swiggy.com/restaurants");
        Thread.sleep(5000);

        WebElement Signin = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/header/div/div/ul/li[1]/div/span[2]"));
        Thread.sleep(2000);
        Signin.click();

        WebElement Username = driver.findElement(By.cssSelector("input[class='_5ZhdF']"));
        Thread.sleep(2000);
        Username.sendKeys("9403494939");

        WebElement Signbuttun = driver.findElement(By.cssSelector("a[class='lyOGZ']"));
        Thread.sleep(2000);
        Signbuttun.click();




        //(//input[@class='_5ZhdF'])[2] ...........Name
        // & (//input[@class='_5ZhdF'])[3].........Email

        //a[class='lyOGZ'].......Continue login
    }
}








































