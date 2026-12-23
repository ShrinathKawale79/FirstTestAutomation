package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/nestedframes");
        Thread.sleep(2000);

        WebElement ParentPage = driver.findElement(By.xpath("//iframe[@id='frame1']"));
        driver.switchTo().frame(ParentPage);
        Thread.sleep(2000);

        WebElement Childpage = driver.findElement(By.xpath("//iframe[@srcdoc]"));
        driver.switchTo().frame(Childpage);
        Thread.sleep(2000);

        WebElement Childtext = driver.findElement(By.xpath("//p[text()='Child Iframe']"));
        System.out.println(Childtext.getText());
        Thread.sleep(2000);


        driver.switchTo().parentFrame();

        WebElement Parenttext = driver.findElement(By.xpath("//body"));
        System.out.println(Parenttext.getText());
        Thread.sleep(2000);


        driver.switchTo().defaultContent();

        WebElement mainpagetext = driver.findElement(By.xpath("//h1[text()='Nested Frames']"));
        System.out.println(mainpagetext.getText());
        Thread.sleep(2000);

        driver.quit();


    }
}
