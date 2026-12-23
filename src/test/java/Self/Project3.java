package Self;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
public class Project3 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        // one wait object used for login
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // wait for username field, then type
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        username.sendKeys("standard_user");

        // wait for password field, then type
        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        password.sendKeys("secret_sauce");

        // wait for Login button, then click
        WebElement Login = wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button")));
        Login.click();



        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement ProductAddcart = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        ProductAddcart.click();


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement cart = driver.findElement(By.className("shopping_cart_link"));
        cart.click();


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement Checkout = driver.findElement(By.id("checkout"));
        Checkout.click();


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement firstName = driver.findElement(By.id("first-name"));
        firstName.sendKeys("Test");


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement lastName = driver.findElement(By.id("last-name"));
        lastName.sendKeys("User");


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement postalCode = driver.findElement(By.id("postal-code"));
        postalCode.sendKeys("413512");


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement Continue = driver.findElement(By.id("continue"));
        Continue.click();


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement Finish = driver.findElement(By.id("finish"));
        Finish.click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement download = driver.findElement(By.cssSelector("#generate-pdf-order"));
        download.click();


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement message = driver.findElement(By.className("complete-header"));
        String actual = message.getText();

        if (actual.equals("Thank you for your order!")) {
            System.out.println("PASS - Order placed: " + actual);
        } else {
            System.out.println("FAIL - Got: " + actual);
        }


    }
}