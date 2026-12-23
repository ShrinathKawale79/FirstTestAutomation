package test.Javascript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Self {

    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");
        Thread.sleep(5000);

        WebElement FindMobile = driver.findElement(By.xpath("(//span[text()='Sign in'])[2]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("argument[0].scrolintoview(true);",FindMobile);
        FindMobile.click();

      //  js.executeScript("window.scrollBy(0, 3000)"); // Scroll Down
       // Thread.sleep(5000);

       // js.executeScript("window.scrollBy(0, -2000)"); // Scroll Up
      //  Thread.sleep(5000);


        // Actions as = new Actions(driver);
        //as.moveToElement(FindMobile).click().build().perform();


    }


}
