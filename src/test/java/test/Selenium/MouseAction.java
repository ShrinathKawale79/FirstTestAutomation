package test.Selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;


import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class MouseAction {


    public static void main(String[] args) throws InterruptedException, IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        Thread.sleep(5000);

        WebElement Mobile = driver.findElement(By.xpath("//a[@data-csa-c-content-id='nav_cs_mobiles']"));
        WebElement Searchbar = driver.findElement(By.xpath("//div[@class='nav-search-field ']"));

        Actions act = new Actions(driver);

        act.dragAndDrop(Mobile, Searchbar).perform();
        Thread.sleep(5000);


        WebElement Searbutton = driver.findElement(By.cssSelector("input#nav-search-submit-button"));
        Thread.sleep(2000);
        Searbutton.click();

       // String Title = driver.getTitle();
       // System.out.println(Title);

     // String url = driver.getCurrentUrl();
      //  System.out.println(url);

        //Take screenshot

        //TakesScreenshot sc = (TakesScreenshot) driver;
       // File source = sc.getScreenshotAs(OutputType.FILE);
       // String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-mm-yyyy HHMMSS"));
       // File dest = new File("C:\\Users\\Shrinath\\Music\\Test\\Defect1" + timestamp + ".Png");
       // FileHandler.copy(source,dest);
        //Thread.sleep(2000);


        //Javascript//

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0, 3000)");
        Thread.sleep(2000);


        WebElement Signin = driver.findElement(By.xpath("(//span[@class='a-button-inner'])[12]"));
        js.executeScript("arguments[0].scrollIntoView(true);",Signin);
        Signin.click();

    }
}
