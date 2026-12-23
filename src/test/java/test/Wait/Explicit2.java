package test.Wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Explicit2 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");

        // one wait object used everywhere
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // wait for Sign in link, then click
        WebElement signIn = wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-link-accountList")));
        signIn.click();

        // wait for the mobile/email field, then type
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='ap_email_login' or @id='ap_email']")));
        username.sendKeys("9403494939");

        // wait for Continue button, then click
        WebElement Login = wait.until(ExpectedConditions.elementToBeClickable(By.id("continue")));
        Login.click();

        // wait for password field, then type
        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_password")));
        password.sendKeys("Pass@1234");

        // wait for Sign in button, then click
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(By.id("signInSubmit")));
        submit.click();

        // final sign in button (only if Amazon shows it in your flow)
        WebElement Finallogin = wait.until(ExpectedConditions.elementToBeClickable(By.id("auth-signin-button")));
        Thread.sleep(15000);
        Finallogin.click();

        // wait for search box, then type
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
        searchBox.sendKeys("women gift");

        // wait for search button, then click
        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-search-submit-button")));
        search.click();


        Wait<WebDriver> wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@data-component-type='s-search-result'])[1]//span/input")));
        WebElement ProductAddcart = driver.findElement(By.xpath("(//div[@data-component-type='s-search-result'])[1]//span/input"));
        Actions act = new Actions(driver);
        act.moveToElement(ProductAddcart).click().build().perform();

        Thread.sleep(5000);
        WebElement cart = driver.findElement(By.cssSelector("div#nav-cart-count-container"));
        cart.click();


        Wait<WebDriver> wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait3.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-a-selector='increment")));
        WebElement AddQty = driver.findElement(By.cssSelector("button[data-a-selector='increment']"));
        AddQty.click();


        Wait<WebDriver> wait4 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait4.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-a-selector='decrement']")));
        WebElement RemoveAddQty = driver.findElement(By.cssSelector("button[data-a-selector='decrement']"));
        RemoveAddQty.click();


        Wait<WebDriver> wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='proceedToRetailCheckout']")));
        WebElement ProceedBuy = driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']"));
        ProceedBuy.click();


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement ChangeAddress = driver.findElement(By.xpath("(//span[@class='a-declarative'])[5]"));
        ChangeAddress.click();


        Wait<WebDriver> wait6 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait6.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type='radio'])[1]")));
        WebElement AddressSelect = driver.findElement(By.xpath("(//input[@type='radio'])[1]"));
        AddressSelect.click();


        Wait<WebDriver> wait7 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait7.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@aria-labelledby='checkout-primary-continue-button-id-announce']")));
        WebElement DeliverAddress = driver.findElement(By.xpath("//input[@aria-labelledby='checkout-primary-continue-button-id-announce']"));
        DeliverAddress.click();


        Wait<WebDriver> wait8 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait8.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type='radio'])[7]")));
        WebElement Paymentoption = driver.findElement(By.xpath("(//input[@type='radio'])[7]"));
        Paymentoption.click();


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement Proceedpayment = driver.findElement(By.xpath("//input[@aria-labelledby='checkout-primary-continue-button-id-announce']"));
        Proceedpayment.click();


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement Placeorder = driver.findElement(By.xpath("(//input[@name='placeYourOrder1'])[4]"));
        Placeorder.click();


    }
}