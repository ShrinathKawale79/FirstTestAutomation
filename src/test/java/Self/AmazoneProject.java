package Self;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AmazoneProject {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");

        // one wait object used everywhere (no implicit wait mixed in)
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
        // 15 sec sleep = time for OTP / captcha entered manually
        Thread.sleep(15000);
        WebElement Finallogin = wait.until(ExpectedConditions.elementToBeClickable(By.id("auth-signin-button")));
        Finallogin.click();

        // wait for search box, then type
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
        searchBox.sendKeys("women gift");

        // wait for search button, then click
        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-search-submit-button")));
        search.click();

        // wait for first product, then click using Actions
        WebElement Product = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@data-component-type='s-search-result'])[1]//span/input")));
        Actions act = new Actions(driver);
        act.moveToElement(Product).click().build().perform();

        // wait 3 sec so item is added and the popup / header refresh finishes
        Thread.sleep(3000);

        // open cart directly (no popup or stale element problem)
        driver.get("https://www.amazon.in/gp/cart/view.html");

        // increase quantity
        WebElement AddQty = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-a-selector='increment']")));
        AddQty.click();

        // decrease quantity
        WebElement RemoveAddQty = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-a-selector='decrement']")));
        RemoveAddQty.click();

        // proceed to buy
        WebElement ProceedBuy = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='proceedToRetailCheckout']")));
        ProceedBuy.click();

        // change address
        WebElement ChangeAddress = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@class='a-declarative'])[5]")));
        ChangeAddress.click();

        // wait 2 sec so the address list loads
        Thread.sleep(2000);

        // select address (JavaScript click works even if the radio is hidden or covered)
        WebElement AddressSelect = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//input[@type='radio'])[1]")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", AddressSelect);

        // deliver to this address
        WebElement DeliverAddress = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@aria-labelledby='checkout-primary-continue-button-id-announce']")));
        DeliverAddress.click();

        // select payment option (JavaScript click)
        WebElement Paymentoption = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//input[@type='radio'])[7]")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", Paymentoption);

        // continue to payment
        WebElement Proceedpayment = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@aria-labelledby='checkout-primary-continue-button-id-announce']")));
        Proceedpayment.click();

        // place order
        // WARNING: this places a REAL order on real Amazon. Keep it commented while practicing.
        // WebElement Placeorder = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@name='placeYourOrder1'])[4]")));
        // Placeorder.click();

    }
}