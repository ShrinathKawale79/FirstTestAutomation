package Flipcart;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Project {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");

        WebElement username = driver.findElement(By.xpath("//input[@type='number']"));
        username.sendKeys("9284782299");

        Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Continue']")));
        WebElement LoginBtn = driver.findElement(By.xpath("//button[text()='Continue']"));
        LoginBtn.click();

        // enter OTP manually
        Thread.sleep(15000);
        WebElement verifyOtp = driver.findElement(By.xpath("//button[text()='Verify']"));
        verifyOtp.click();

        // click Beauty category
        Thread.sleep(5000);
        WebElement beauty = driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div/div/div[2]/div/div/div/div/div/header/div[1]/div[1]/form/div/div/input"));
        beauty.sendKeys("girl toys");


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement serachbtn = driver.findElement(By.xpath("(//button[@class='XFwMiH'])[1]//*[name()='svg']"));
        serachbtn.click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement sortprice = driver.findElement(By.xpath("//div[text()='Newest First']"));
        sortprice.click();

        Thread.sleep(5000);
        WebElement Product = driver.findElement(By.xpath("(//a[@class='pIpigb'])[1]"));
        Actions act = new Actions(driver);
        act.moveToElement(Product).click().build().perform();

        Thread.sleep(5000);
        WebElement Addcart = driver.findElement(By.xpath("//div[text()='Add to cart']"));
        Addcart.click();

        Thread.sleep(5000);
        WebElement GotoCart = driver.findElement(By.xpath("(//span[@class='v1zwn28'])[3]"));
        GotoCart.click();











    }
}