package Self;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Project2 {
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

        // wait for first product that really has Add to cart button, then click
        WebElement ProductAddcart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@data-component-type='s-search-result']//*[@name='submit.addToCart'])[1]")));
        Actions act = new Actions(driver);
        act.moveToElement(ProductAddcart).click().build().perform();

        // give Amazon time to add the product, then open cart page directly (no icon click)
        Thread.sleep(5000);
        driver.get("https://www.amazon.in/gp/cart/view.html");

        // wait for plus button, then click
        WebElement AddQty = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-a-selector='increment']")));
        AddQty.click();

        // wait for minus button, then click
        WebElement RemoveAddQty = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-a-selector='decrement']")));
        RemoveAddQty.click();

        // wait for Proceed to Buy, then click
        WebElement ProceedBuy = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='proceedToRetailCheckout']")));
        ProceedBuy.click();

        // wait for Deliver to this address button, then click

        // wait for payment option, then select
        Thread.sleep(5000);
        WebElement Paymentoption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type='radio'])[7]")));
        Paymentoption.click();

        // wait for continue payment button, then click
        WebElement Proceedpayment = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@aria-labelledby='checkout-primary-continue-button-id-announce']")));
        Proceedpayment.click();

        // wait for place order button, then click
        WebElement Placeorder = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@name='placeYourOrder1'])[4]")));
        Placeorder.click();

    }
}