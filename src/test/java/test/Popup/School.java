package test.Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class School {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.w3schools.com/js/js_popup.asp");
        Thread.sleep(2000);

        WebElement alert = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[1]"));

        alert.click();
        Thread.sleep(2000);



        ArrayList<String> address1 = new ArrayList<String>(driver.getWindowHandles());


        for (int i = 0; i < address1.size(); i++)
        {
            System.out.println(address1.get(i));
        }

        driver.switchTo().window(address1.get(1));//go to child page
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(2000);//work on child page
        driver.close();

        driver.switchTo().window(address1.get(0));//go to child page
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(2000);
        driver.quit();



    }
}
