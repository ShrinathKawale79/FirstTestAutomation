package Screenshot;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;//use this handler always for takescreenshot


import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Demo {

//During Test case execution we found defect so that defect screen shot take by using TakesScreenshot code
    public static void main(String[] args) throws InterruptedException,IOException {

        WebDriver driver = new ChromeDriver();
        Thread.sleep(2000);

        driver.get("https://www.amazon.in");
        Thread.sleep(2000);

       TakesScreenshot S = (TakesScreenshot) driver;//upact the chromedriver in to TakesScreenshot by using driver
        File Source = S.getScreenshotAs(OutputType.FILE);
        File dest = new File("C:\\Users\\Shrinath\\Music\\Test\\Testcase100.png");//pass path in argument
        FileHandler.copy(Source,dest);
        Thread.sleep(2000);

//change name/multiple screenshot we take

        for (int i=0; i<5; i++)
        {
            File Source1 = S.getScreenshotAs(OutputType.FILE);
            String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HHmmss"));
            File dest1 = new File("C:\\Users\\Shrinath\\Music\\Test\\Testcase200" + timeStamp + ".png");//pass path in argument
            FileHandler.copy(Source1,dest1);
            Thread.sleep(2000);

        }







    }
}
