package test.Wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.time.Duration;

public class Demo {

    public class Selenium_20 {

        public static void main(String[] args) throws IOException {

            WebDriver driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.manage().window().maximize();

            driver.get("https://www.w3schools.com/html/html_tables.asp");

            // Selenium Waits

            // delay and Wait
            // delay -> Fixed time to pause the script -> Thread.sleep(5000);
            // wait -> Waiting to make certain condition to be true -> Wait till page load, wait till element to be displayed
            // Wait for 5 sec to displayed Login Button
            // If button displayed in 3 sec then waiting will be over

            // Wait ->  Total/Maximum Waiting Time  + Condition + Frequency (Checking condition)

            // Types of Waits in Selenium
            // Type                  What can be changed  by user                                  Fixed
            // Implicit Wait => Total/Maximum Waiting Time                                         Condition + Frequency
            // Explicit Wait => Total/Maximum Waiting Time  + Condition                            Frequency
            // Fluent Wait   => Total/Maximum Waiting Time  + Condition + Frequency                NA

            //  // Implicit Wait => Total/Maximum Waiting Time

            // Deprecated in 4.0.0 | Used in 3.x.x version
            // driver.manage().timeouts().implicitlyWait(long time, TimeUnit timeUnit);
            // driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); // 10 Sec
            // driver.manage().timeouts().implicitlyWait(2000, TimeUnit.MILISECONDS); // 2000 mSec => 2Sec

            // New Method added on 4.0.0 and removed in later version.
            // driver.manage().timeouts().implicitlyWait(Duration duration);

            // Important point if Implicit Waits :
            // Implicit Wait is applicable to the all element on the browser
            // It is applicable through-out the browser
            // it is applicable to the all pages of the browser
            // Condition - Visibility of Element
            // driver.manage().timeouts().implicitlyWait(Duration duration);
            // driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000)); // 5000 mSec -> 5 Sec
            // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // 10 Sec

            // Example :
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            // Total/Maximum Waiting Time => User Define - 10Sec
            // Condition -> Fixed => Visibility of Element i.e. Ignore the NoSuchElementException
            // Frequency -> 2 Times in given waiting time
            // 0 Sec -> 1st attempt    AND  aftr 10 Sec -> 2nd Attempt

            // If element find in 1st attempt then no implicit waiting time is applied, No waiting
            // If element is NOT find in 1st attempt then implicit wait will apply/act and waiting is started

            // Execution:
            //Step 1 :  1 attempt -> Find the element on browser -> Result NoSuchElementException
            //Step 2 : Ignore the Exception and Wait apply -> Waiting Time Start -> Wait for give waiting time i.e. 10 Sec
            //Step 3 : After Waiting Time Over : 10 Sec is passed - Serch the element again
            // 2nd attempt -> Find the element on browser
            // Result -> Locator is mattched - Element is Found -> Store the WebElement and go to next line
            // Result ->  Result NoSuchElementException -> Throw the execptiopn and stop the execution
            WebElement UserName = driver.findElement(By.xpath("//input[@id='username']"));

            // Execution:
            //Step 1 :  1 attempt -> Find the element on browser -> Result NoSuchElementException
            //Step 2 : Ignore the Exception and Wait apply -> Waiting Time Start -> Wait for give waiting time i.e. 10 Sec
            //Step 3 : After Waiting Time Over : 10 Sec is passed - Serch the element again
            // 2nd attempt -> Find the element on browser
            // Result -> Locator is mattched - Element is Found -> Store the WebElement and go to next line
            // Result ->  Result NoSuchElementException -> Throw the execptiopn and stop the execution
            WebElement password = driver.findElement(By.xpath("//input[@id='password']"));

            // Execution:
            //Step 1 :  1 attempt -> Find the element on browser -> Result NoSuchElementException
            //Step 2 : Ignore the Exception and Wait apply -> Waiting Time Start -> Wait for give waiting time i.e. 10 Sec
            //Step 3 : After Waiting Time Over : 10 Sec is passed - Serch the element again
            // 2nd attempt -> Find the element on browser
            // Result -> Locator is mattched - Element is Found -> Store the WebElement and go to next line
            // Result ->  Result NoSuchElementException -> Throw the execptiopn and stop the execution
            WebElement loginbutt = driver.findElement(By.xpath("//input[@id='login']"));



        }
    }
}
