package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        Thread.sleep(2000);

        WebElement Loginpage = driver.findElement(By.xpath("(//button[@class='nav-flyout-button nav-icon nav-arrow'])[2]"));
        Loginpage.click();

        WebElement signup = driver.findElement(By.xpath("(//span[contains(text(),'Sign in')])[1]"));
        signup.click();

        WebElement Username = driver.findElement(By.cssSelector("input#ap_email_login"));
        Username.sendKeys("9403494939");

        WebElement Code = driver.findElement(By.xpath("//span[@data-action='a-dropdown-button']"));
        WebElement LoginButton = driver.findElement(By.xpath("(//a[text()='Privacy Notice'])[2]"));
        Thread.sleep(5000);



        Select s = new Select(Code);
        s.selectByIndex(107);
        Thread.sleep(5000);








    }
}
