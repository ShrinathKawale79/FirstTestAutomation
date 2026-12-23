package Self;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Amazone {
    public static void main(String[] args) throws InterruptedException{

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");
        Thread.sleep(2000);



        WebElement Login = driver.findElement(By.xpath("(//span[text()='Sign in'])[2]"));
        Login.click();
        Thread.sleep(2000);


        WebElement Username = driver.findElement(By.cssSelector("input#ap_email_login"));
        Username.sendKeys("9403494939");
        Thread.sleep(2000);



        WebElement LoginButton = driver.findElement(By.cssSelector("input[class='a-button-input']"));
        LoginButton.click();
        Thread.sleep(5000);







}}
