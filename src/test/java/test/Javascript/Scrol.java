package test.Javascript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrol {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in");
        Thread.sleep(5000);

        WebElement link = driver.findElement(By.xpath("(//span[text()='Sign in'])[2]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;//syntax
        // Methods to perform Scroll Actions

        js.executeScript("window.scrollBy(0, 3000)"); // Scroll Down
        Thread.sleep(5000);

        js.executeScript("window.scrollBy(0, -2000)"); // Scroll Up
        Thread.sleep(5000);

        js.executeScript("window.scrollBy(1000, 0)"); // Scroll Right[bottom]
        Thread.sleep(5000);

        js.executeScript("window.scrollBy(-1000, 0)"); // Scroll Left[bottom]
        Thread.sleep(5000);

        // Scroll down until the target Web Element i.e. 'link' is displayed.
        js.executeScript("arguments[0].scrollIntoView(true);", link);//scrol down till target
        link.click();
        Thread.sleep(5000);




//https://www.flipkart.com/

        //(//div[@class='_3n8fna1co _3n8fna10j _3n8fnaod _3n8fna1 _3n8fnac7 _1i2djtb9 _1i2djt0 _9nihix56'])[13]
    }

}