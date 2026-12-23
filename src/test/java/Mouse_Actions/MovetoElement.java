package Mouse_Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MovetoElement {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");
        Thread.sleep(2000);


        WebElement accList = driver.findElement(By.xpath("//span[contains(text(),'Account & Lists')]"));
        WebElement yourOrder = driver.findElement(By.xpath("//span[contains(text(),'Your Orders')]"));

        Actions act = new Actions(driver);
        Thread.sleep(5000);
        act.moveToElement(accList).moveToElement(yourOrder).click().build().perform();


    }
}
