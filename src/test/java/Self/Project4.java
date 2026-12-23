package Self;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Project4 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com/");

        // one wait object used for alert and popup
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement LoginBtn = driver.findElement(By.xpath("//a[text()='Log in']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        LoginBtn.click();


        WebElement Username = driver.findElement(By.cssSelector("input#loginusername"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Username.sendKeys("9403494939");

        WebElement Password = driver.findElement(By.cssSelector("input#loginpassword"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Password.sendKeys("Pass@123");

        WebElement Signin = driver.findElement(By.xpath("//button[text()='Log in']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Signin.click();

        Thread.sleep(5000);
        WebElement Laptops = driver.findElement(By.xpath("//a[text()='Laptops']"));
        Laptops.click();


        Thread.sleep(5000);
        WebElement Product = driver.findElement(By.xpath("//a[text()='Sony vaio i5']"));
        System.out.println(Product.getText());
        Product.click();

        Thread.sleep(5000);
        WebElement Addcart = driver.findElement(By.xpath("//a[text()='Add to cart']"));
        Addcart.click();

        Thread.sleep(7000);
        WebElement cart = driver.findElement(By.xpath("//a[text()='Cart']"));
        cart.click();


        Thread.sleep(6000);
        WebElement placeorder = driver.findElement(By.xpath("//button[text()='Place Order']"));
        placeorder.click();


        Thread.sleep(6000);
        WebElement name = driver.findElement(By.xpath("//input[@id='name']"));
        name.sendKeys("Shrinath Kawale");

        Thread.sleep(7000);
        WebElement Country = driver.findElement(By.xpath(" //input[@id='country']"));
        Country.sendKeys("India");

        Thread.sleep(6000);
        WebElement City = driver.findElement(By.xpath("//input[@id='city']"));
        City.sendKeys("Latur");

        Thread.sleep(6000);
        WebElement Card = driver.findElement(By.xpath("//input[@id='card']"));
        Card.sendKeys("9403494949");


        Thread.sleep(6000);
        WebElement Month = driver.findElement(By.xpath("//input[@id='month']"));
        Month.sendKeys("April");

        Thread.sleep(7000);
        WebElement Year = driver.findElement(By.xpath("//input[@id='year']"));
        Year.sendKeys("2025");


        Thread.sleep(6000);
        WebElement Buy = driver.findElement(By.xpath("//button[text()='Purchase']"));
        Buy.click();

        Thread.sleep(5000);
        WebElement ConformOrder = driver.findElement(By.xpath("//button[@class='confirm btn btn-lg btn-primary']"));
        ConformOrder.click();

        Thread.sleep(6000);
        WebElement Logout = driver.findElement(By.xpath("//a[text()='Log out']"));
        Logout.click();




    }
}