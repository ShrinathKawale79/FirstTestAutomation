package test.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class New {

        public static void main(String[] args) throws InterruptedException {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.amazon.in");
            Thread.sleep(2000);

            WebElement search = driver.findElement(By.xpath("//input[@aria-label='Search Amazon.in']"));
            search.sendKeys("Mobile");
            Thread.sleep(2000);

            WebElement searchButton = driver.findElement(By.cssSelector("input#nav-search-submit-button"));
            searchButton.click();
            Thread.sleep(4000); // wait for results page BEFORE findElements

            List<WebElement> eles = driver.findElements(By.xpath("//div[@role='listitem']//a[@role='button']/i/span"));
            System.out.println("Elements found: " + eles.size());

            for (int i = 0; i < eles.size(); i++)
            {
                String rating = eles.get(i).getAttribute("textContent");
                System.out.println(rating);
            }






        }
    }
