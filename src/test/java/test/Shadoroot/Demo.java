package Calander;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Demo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://jqueryui.com/datepicker/");

        driver.switchTo().frame(0);

        driver.findElement(By.id("datepicker")).click();

        List<WebElement> dates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td/a"));

        String expectedDate = "16" ;

        for(WebElement date : dates){

            if(date.getText().equals(expectedDate) )
            {
                date.click();
                return ;
            }
        }
    }
}