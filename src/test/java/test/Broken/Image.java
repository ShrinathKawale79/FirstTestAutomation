package test.Broken;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Image {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");
        Thread.sleep(5000);

        // How to validate broken images
        List<WebElement> images = driver.findElements(By.tagName("img"));
        System.out.println("Total images: " + images.size());

        for (WebElement image : images)
        {
            String srcValue = image.getAttribute("src");

            if (srcValue != null && !srcValue.isBlank()) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                boolean isLoaded = (Boolean) js.executeScript("return arguments[0].complete && arguments[0].naturalWidth > 0;", image);

                if (isLoaded) {
                    System.out.println("Valid Image " + srcValue);
                } else {
                    System.out.println("Invalid Image " + srcValue);
                }
            }
        }

        driver.quit();
    }
}