package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        WebElement searchbox = driver.findElement(By.cssSelector("input#twotabsearchtextbox"));
        searchbox.sendKeys("Mobile");

        WebElement search_Button = driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
        search_Button.click();


        //WebElement Signup_Button = driver.findElement(By.xpath("(//button[@class='nav-flyout-button nav-icon nav-arrow'])[2]"));
        // Signup_Button.click();


        // WebElement Mobile_Accseries = driver.findElement(By.xpath("(//span[contains(text(),'Mobiles & Accesso')])[1] & //h2[contains(text(),'Mobiles & Acces')]"));
        //  Mobile_Accseries.click();


    }
}
