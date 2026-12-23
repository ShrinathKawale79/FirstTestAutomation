package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumThird {

    public static void main(String[] args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.selenium.dev/");
        Thread.sleep(2000);

        //8.Close() method-it can be used for close  current tab/broser where selenium is focused

        //driver.close();

        //9.Quit() method-it can be used for close browser/tab opened by selenium

        driver.quit();











    }

}
