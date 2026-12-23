package test.Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.util.ArrayList;

public class Example2 {







        public static void main(String[] args) throws InterruptedException, IOException {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get("https://www.w3schools.com/js/js_popup.asp");
            Thread.sleep(5000);

            WebElement alert = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[1]"));
            WebElement confim = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[2]"));
            WebElement prompt = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[3]"));
            WebElement line = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[4]"));

            // main browser   0   0   0
            alert.click();  // 2  2   4
            confim.click(); // 3  3   3
            prompt.click(); // 4  1   1
            line.click();   // 1  4   2

            //   ArrayList<String> address = driver.getWindowHandles();   -- Wrong

            System.out.println("--------- Main browser Address -----------");
            System.out.println(driver.getWindowHandle()); // MAIN page address

            System.out.println("--------- Main browser and Child Browser Address Open by selenium ---------");
            ArrayList<String> address = new ArrayList<String>(driver.getWindowHandles()); // 5 string

            for (int i = 0; i < address.size(); i++) {
                System.out.println(address.get(i));
            }

            System.out.println("--------- URL's based on index ---------");
            driver.switchTo().window(address.get(0));
            System.out.println(driver.getCurrentUrl());
            Thread.sleep(5000);

            driver.switchTo().window(address.get(1));
            System.out.println(driver.getCurrentUrl());
            Thread.sleep(5000);

            driver.switchTo().window(address.get(2));
            System.out.println(driver.getCurrentUrl());
            Thread.sleep(5000);

            driver.switchTo().window(address.get(3));
            System.out.println(driver.getCurrentUrl());
            Thread.sleep(5000);

            driver.switchTo().window(address.get(4));
            System.out.println(driver.getCurrentUrl());
            Thread.sleep(5000);

        }
    }

