package test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript {


    public static void main(String[] args) throws Exception{

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("");
        Thread.sleep(2000);



        // What is JavascriptExecutor
        // How to perform the JavaScript action
        // How to scroll-down the application
        // How to perform scroll-down

        WebElement link = driver.findElement(By.xpath("(//span[text()='Sign in'])[2]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", link); // Scroll Down

        js.executeScript("window.scrollBy(0, -500)"); // Scroll Up - To perform mouse action

        link.click();

        // Methods to perform Scroll Actions

        js.executeScript("window.scrollBy(0, 3000)"); // Scroll Down

        js.executeScript("window.scrollBy(0, -2000)"); // Scroll Up

        js.executeScript("window.scrollBy(1000, 0)"); // Scroll Right

        js.executeScript("window.scrollBy(-1000, 0)"); // Scroll Left

        // Scroll down until the target Web Element i.e. 'link' is displayed.
        js.executeScript("arguments[0].scrollIntoView(true);", link);

    }
}



