package test.Wait;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class Implicit {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.w3schools.com/html/html_tables.asp");

//with the help of Wait  when i check webelement & there exception can be show NosuchElement exception found
//ignore that exception & apply implicit wait so due to apply this wait element can be found & in wait i apply 10sec delay
//so it could not wait till 10 sec delay if the element can be found before 10 sec it can be fetch/show/perform element functionality
//so wait can save time also & handle the exception of Nosuchelement Exception

//most of when we check the test cases we can use Wait insted of Thread sleep








    }
}
