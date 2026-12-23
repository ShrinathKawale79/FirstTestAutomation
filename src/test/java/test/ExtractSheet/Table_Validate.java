package test.ExtractSheet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

public class Table_Validate {

    public class Selenium_18 {

        public static void main(String[] args) {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get("https://www.w3schools.com/html/html_tables.asp");

            // Task 3 - Get the cell data from HTML table and validate it with the Collection

            // Expected Data (Collection)
            List<String> expected = new ArrayList<String>();
            expected.add("Alfreds Futterkiste");
            expected.add("Maria Anders");
            expected.add("Germany");

            // Actual Data (HTML table, row 2 -> all cells)
            List<WebElement> cells = driver.findElements(By.xpath("//table[@id='customers']//tr[2]//td"));

            for(int i=0 ; i<cells.size() ; i++)
            {
                String actual = cells.get(i).getText();

                // HTML Cell 1 == Collection Cell 1
                if(actual.equals(expected.get(i)))
                {
                    System.out.println("Test Pass for Cell " + (i+1));
                }
                else
                {
                    System.out.println("Test Fail for Cell " + (i+1));
                }
            }

            driver.quit();
        }
    }
}
