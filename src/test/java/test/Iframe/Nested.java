package test.Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;

public class Nested {



        public static void main(String[] args) throws InterruptedException, IOException {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get("https://the-internet.herokuapp.com/nested_frames");
            Thread.sleep(3000);

            // Main page -> frame-top (parent frame)
            driver.switchTo().frame("frame-top");

            // frame-top -> frame-middle (child of child frame)
            driver.switchTo().frame("frame-middle");
            WebElement middle = driver.findElement(By.id("content"));
            System.out.println("Middle frame text : " + middle.getText());
            Thread.sleep(2000);

            // parentFrame() -> goes up ONE level (frame-middle -> frame-top)
            driver.switchTo().parentFrame();

            // Now we are in frame-top, so we can switch to its other child frames
            driver.switchTo().frame("frame-left");
            WebElement left = driver.findElement(By.tagName("body"));
            System.out.println("Left frame text : " + left.getText());
            Thread.sleep(2000);

            // defaultContent() -> goes straight to the MAIN page from any depth
            driver.switchTo().defaultContent();

            // Main page -> frame-bottom
            driver.switchTo().frame("frame-bottom");
            WebElement bottom = driver.findElement(By.tagName("body"));
            System.out.println("Bottom frame text : " + bottom.getText());
            Thread.sleep(2000);


        }
    }

