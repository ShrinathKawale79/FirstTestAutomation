package test.Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Self {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.w3schools.com/js/js_popup.asp");
        Thread.sleep(2000);

        WebElement Page1 = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[2]"));
        Page1.click();
        Thread.sleep(2000);

        ArrayList<String> Address = new ArrayList<String>(driver.getWindowHandles());

        driver.switchTo().window(Address.get(1));
        Thread.sleep(2000);


        WebElement targetframe = driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
        driver.switchTo().frame(targetframe);

        WebElement tryit = driver.findElement(By.xpath("//button[text()='Try it']"));
        tryit.click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();

        //Go back to parent page

        driver.switchTo().parentFrame();

        //perform operation on parent page

        WebElement mainpage = driver.findElement(By.cssSelector("a#getwebsitebtn"));
        mainpage.click();
        Thread.sleep(2000);
        driver.close();
        Thread.sleep(5000);






























    }
}
