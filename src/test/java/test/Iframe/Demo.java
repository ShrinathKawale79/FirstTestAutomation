package test.Iframe;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.util.ArrayList;

public class Demo {

    public static void main(String[] args) throws InterruptedException, IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.w3schools.com/js/js_popup.asp");
        Thread.sleep(1000);

        WebElement confim = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[2]"));
        confim.click();

        ArrayList<String> S = new ArrayList<String>(driver.getWindowHandles());
        driver.switchTo().window(S.get(1));
        Thread.sleep(2000);


        WebElement targetframe = driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
        driver.switchTo().frame(targetframe);

        WebElement tryit = driver.findElement(By.xpath("//button[text()='Try it']"));
        tryit.click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();


        // switch back to main page
        driver.switchTo().parentFrame();

        WebElement mainpage = driver.findElement(By.cssSelector("a#getwebsitebtn"));
        mainpage.click();
        Thread.sleep(2000);

        driver.switchTo().defaultContent();


    }
}

