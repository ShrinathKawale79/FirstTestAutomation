package test.Popup;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;

public class AleartPopup {





        public static void main(String[] args) throws InterruptedException, IOException {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://demo.automationtesting.in/Alerts.html");
            Thread.sleep(3000);

            WebElement alertExample = driver.findElement(By.xpath("//a[contains(text(), 'Alert with Textbox')]"));
            alertExample.click();
            Thread.sleep(3000);

            WebElement clickButton = driver.findElement(By.cssSelector("button[class='btn btn-info']"));
            clickButton.click();
            Thread.sleep(3000);

            // Handling Alert popup
            Alert altPopup = driver.switchTo().alert();

            String text = altPopup.getText();
            System.out.println(text);
            Thread.sleep(3000);

            altPopup.sendKeys("Shrinath");
            Thread.sleep(5000);

            altPopup.accept();



        }
    }

