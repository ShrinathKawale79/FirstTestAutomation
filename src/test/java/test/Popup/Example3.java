package test.Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.util.ArrayList;

public class Example3 {


        public static void main(String[] args) throws InterruptedException, IOException {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get("https://www.w3schools.com/js/js_popup.asp");
            Thread.sleep(5000);

            WebElement alert = driver.findElement(By.xpath("(//a[text()='Try it Yourself »'])[1]"));
            alert.click();

            // Approach 2 : Switch to Child browser popup using List Collection based on Index logic
            ArrayList<String> address1 = new ArrayList<String>(driver.getWindowHandles());

            //driver reference is switched to child browser
            // After this, All actions called through driver. will be performed on Child Browser
            driver.switchTo().window(address1.get(1)); // Switched to Child Browser

            // Element on Child Browser
            WebElement GetYourWebsite = driver.findElement(By.cssSelector("a#getwebsitebtn"));
            alert.click();

        }
    }

