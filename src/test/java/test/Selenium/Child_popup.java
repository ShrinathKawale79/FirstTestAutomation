package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Child_popup {


    public static void main(String[] args)throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/window.xhtml");
        Thread.sleep(2000);

        WebElement Childpopup = driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[1]"));
        Thread.sleep(2000);
        Childpopup.click();

        ArrayList<String> Address = new ArrayList<String>(driver.getWindowHandles());

        for (int i = 0; i<Address.size(); i++)
        {
            System.out.println(Address.get(i));
        }

        driver.switchTo().window(Address.get(1));//Child page index value is always 1
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(5000);
        driver.close();//close the child page tab

        //Go back to the main page
        driver.switchTo().window(Address.get(0));//main page index value is always 0
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(5000);
        driver.quit();














    }
}
