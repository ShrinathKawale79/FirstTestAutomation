package Mouse_Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDrop {


    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");
        Thread.sleep(2000);


        WebElement Mobile = driver.findElement(By.xpath("//a[text()='Mobiles']"));
        WebElement Search = driver.findElement(By.xpath("//input[@aria-label='Search Amazon.in']"));
        WebElement Searchbutton = driver.findElement(By.cssSelector("input#nav-search-submit-button"));

        Actions act = new Actions(driver);
        Thread.sleep(5000);
        act.moveToElement(Mobile).clickAndHold().moveToElement(Search).release().moveToElement(Searchbutton).click().build().perform();




    }
}