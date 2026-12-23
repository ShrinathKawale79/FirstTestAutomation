package test.Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class PracticeChild {

    public static void main(String[] args)throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/window.xhtml");
        Thread.sleep(5000);


        WebElement Child = driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[1]"));
        Child.click();
        Thread.sleep(2000);

        ArrayList<String> Address = new ArrayList<String>(driver.getWindowHandles());

        for (int i = 0; i<Address.size(); i++)
        {
            System.out.println(Address.get(i));
        }

//1st perform operation on child page
        Thread.sleep(10000);
        driver.switchTo().window(Address.get(1));
        System.out.println(driver.getCurrentUrl());
        driver.close();

//go back to main page..child page
        driver.switchTo().window(Address.get(0));
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(5000);
        driver.quit();
//We check the webelement on software application & some webelement are open in
// different Tab on browser so this open in differnt tab this child browser popup
//so we can perform operation in child browser tab so first we can get the Url of main page &
//Paraent page with the help of arraylist so 1st write arraylist method & get the current url of main & child page
//check url index value because get the url is not in insertation order but alway main/parent page url index value is [1]
//and child page url index value is always 0
//to perform operation in child page then after perform operation on child page go back to parent page so index value will be always [0]
 //multiple tap open when check webelement so those tab are child of child popup
   //child popup table index value is [0],then child of child[2]...

//we can automate child browser tab with the help of List & set method but
//we can Automate with List/Arraylist Method..
//ask in interview be prepered




    }
}
