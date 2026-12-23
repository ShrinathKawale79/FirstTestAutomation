package Screenshot;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Time {
    public static void main(String[] args) throws InterruptedException, IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.flipkart.com/");
        Thread.sleep(5000);

        // Upcast WebDriver into TakesScreenshot
        TakesScreenshot t = (TakesScreenshot) driver;//1
        File source = t.getScreenshotAs(OutputType.FILE);//2

        // Get the system date and time (no / or : allowed in file name)
        String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HHmmss"));//use this//3

        File dest = new File("C:\\Users\\Shrinath\\Music\\Test\\Testcase202 " + timeStamp + ".png");//4

        FileHandler.copy(source, dest);//5
        Thread.sleep(5000);
        driver.quit();


        // System.out.println("Screenshot saved: " + dest.getAbsolutePath());

        //for Take screenshot during test case executin use this folling syntax-as it is

        //TakesScreenshot t = (TakesScreenshot) driver;//1
        //File source = t.getScreenshotAs(OutputType.FILE);//2
        //String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HHmmss"));//use this//3
        //File dest = new File("C:\\Users\\Shrinath\\Music\\Test\\Testcase201 " + timeStamp + ".png");//4
        //FileHandler.copy(source, dest);//5









    }
}


