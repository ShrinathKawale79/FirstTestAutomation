package test.Wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Explicit {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");

        WebElement username = driver.findElement(By.xpath("//input[@type='number']"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        username.sendKeys("9403494939");


        WebElement Login = driver.findElement(By.xpath("//button[text()='Continue']"));

        Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Continue']")));

        Login.click();


        WebElement verify = driver.findElement(By.xpath(" //button[text()='Verify']"));
        Thread.sleep(15000);
        verify.click();

        WebElement mobile = driver.findElement(By.xpath("((//div[@class='_1psv1zeb9 _1psv1ze0 _1psv1zefc'])[1]//div)[6]"));
        Wait<WebDriver> waits = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("((//div[@class='_1psv1zeb9 _1psv1ze0 _1psv1zefc'])[1]//div)[6]")));

        mobile.click();

        WebElement Buy = driver.findElement(By.xpath("(//div[@class='css-g5y9jx'])[318]"));
//Apply explicit wait
        Wait<WebDriver> Witss = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='css-g5y9jx'])[318]")));

        Buy.click();



//2.Explicit wait - can be use for when Timeout exception can be show in result & its root exception is Nosuchelement
//then we have to use Explicit wait or any element is not click or not visibile due time/speed issue
//so that type when scanrio happen during test case automate/execution so we use this explicit method..
//main facr- Explicit wait can be applicable on single webelement & it can be multiple condition is support
//& its frequency is fixed 500ms(0.5sec).if you apply wait 10 sec so it frequency can be check randomly form
//0sec,1sec,1.5sec,2sec,2.5sec,3sec....till 10 sec constantly

//[When to use most-if any webelemnt is not clickable by time speed or not visibile & Timeout exception can be show]

//syntax:-       Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("---------"))); use this



    }
}
