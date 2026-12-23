package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class Demo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://jqueryui.com/datepicker/");

        driver.switchTo().frame(0);
        driver.findElement(By.id("datepicker")).click();

        WebElement forwardArrow = driver.findElement(By.xpath("//a[@title='Next']"));
        WebElement backArrow = driver.findElement(By.xpath("//a[@title='Prev']"));
        WebElement selectedMonthYEar = driver.findElement(By.className("ui-datepicker-title"));

        String expectedMonthYear = "December 2026" ;

        while( !selectedMonthYEar.getText().equals(expectedMonthYear) )
        {
            forwardArrow.click();
        }

        //List<WebElement> dates= driver.findElements(By.xpath("common locator matching to all displyed dates"));
        List<WebElement> dates= driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td/a"));

        String expectedDate = "16" ;

        for(WebElement date : dates){

            if(date.getText().equals(expectedDate) )
            {
                // date.click();
                new Actions(driver).moveToElement(date).click().build().perform();
                return ;
            }
        }
    }
}