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

public class Namechange {


        // During test case execution, if we find a defect, we take its screenshot using TakesScreenshot
        public static void main(String[] args) throws InterruptedException, IOException {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get("https://www.amazon.in");
            Thread.sleep(2000);

            // Upcast the driver into TakesScreenshot
            TakesScreenshot ts = (TakesScreenshot) driver;

            // Change name / multiple screenshots
            for (int i = 0; i < 5; i++) {
                File source1 = ts.getScreenshotAs(OutputType.FILE);
                String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HHmmss"));
                File dest1 = new File("C:\\Users\\Shrinath\\Music\\Test\\Photo " + timeStamp + ".png");
                FileHandler.copy(source1, dest1);
                Thread.sleep(2000); // 2 sec gap keeps every timestamp unique
            }

            driver.quit();
        }
    }

