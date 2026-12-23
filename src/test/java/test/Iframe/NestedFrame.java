package test.Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;

public class NestedFrame {

    public static void main(String[] args) throws InterruptedException, IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoqa.com/nestedframes");
        Thread.sleep(3000);

        // switch to parent frame
        WebElement parentframe = driver.findElement(By.xpath("//iframe[@id='frame1']"));
        driver.switchTo().frame(parentframe);
        Thread.sleep(2000);

        // switch to child frame (child of child iframe)
        WebElement childframe = driver.findElement(By.xpath("//iframe[@srcdoc]"));
        driver.switchTo().frame(childframe);

        WebElement childtext = driver.findElement(By.xpath("//p[text()='Child Iframe']"));
        System.out.println(childtext.getText());
        Thread.sleep(2000);

        // switch back to parent frame
        driver.switchTo().parentFrame();
        WebElement parenttext = driver.findElement(By.xpath("//body"));
        System.out.println(parenttext.getText());
        Thread.sleep(2000);

        // switch to child frame again main page
        driver.switchTo().defaultContent();

        WebElement mainpage = driver.findElement(By.xpath("//h1[text()='Nested Frames']"));
        System.out.println(mainpage.getText());
        Thread.sleep(2000);

        driver.quit();







    }
}


