package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnable {

    public static void main(String[] args)throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/?hl=en");
        Thread.sleep(5000);


        WebElement username = driver.findElement(By.cssSelector("input[name='email']"));
        WebElement password = driver.findElement(By.cssSelector("input[name='pass']"));
        WebElement loginButton = driver.findElement(By.xpath("//div[@aria-label='Log In']"));


        String disabled = loginButton.getAttribute("aria-disabled");
        boolean isButtonEnabled = !"true".equals(disabled);
        System.out.println("Enabled: " + isButtonEnabled);

        if (!isButtonEnabled)
        {
            username.sendKeys("9403494939");
            password.sendKeys("Pass@1234");
        }

        Thread.sleep(2000);

        disabled = loginButton.getAttribute("aria-disabled");
        isButtonEnabled = !"true".equals(disabled);
        System.out.println("Enabled after typing: " + isButtonEnabled);

        if (isButtonEnabled)
        {
            loginButton.click();
        }
        Thread.sleep(5000);




    }
}
