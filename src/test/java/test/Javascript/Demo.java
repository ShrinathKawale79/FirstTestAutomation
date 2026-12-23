package test.Javascript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");
        Thread.sleep(5000);



        // Q.What is JavascriptExecutor[Ask in interview]
        // How to perform the JavaScript action
        // How to scroll-down the application
        // How to perform scroll-down

        WebElement link = driver.findElement(By.xpath("(//span[text()='Sign in'])[2]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;//syntax

        js.executeScript("arguments[0].scrollIntoView(true);", link); // Scroll Down
        link.click();
        Thread.sleep(5000);

        //js.executeScript("window.scrollBy(0, -500)"); // Scroll Up - To perform mouse action but it could not perform





    }
}










