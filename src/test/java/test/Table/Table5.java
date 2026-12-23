package test.Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.ArrayList;
import java.util.List;

public class Table5 {
    public static void main(String[] args) throws InterruptedException{
// Task 3 - Get the cell data from HTML table and validate it with the Collection
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://www.w3schools.com/html/html_tables.asp");


        //Get the cell data from HTML table and validate it with the Collection

        // Actual Data (HTML table, row 2 -> all cells)
        List<WebElement> actual = driver.findElements(By.xpath("//table[@id='customers']//tr[2]//td"));

        // Expected Data (Collection)with the help of arraylist[collection]
        ArrayList<String> expected = new ArrayList<String>();
        expected.add("Alfreds Futterkiste");
        expected.add("Maria Anders");
        expected.add("Germany");

        for (int i = 0; i < actual.size(); i++) {
            String text = actual.get(i).getText();
            System.out.println(text);

            // HTML Cell 1 == Collection Cell 1
            if (actual.equals(expected.get(i))) {
                System.out.println("Test Pass for Cell " + (i + 1));
            } else {
                System.out.println("Test Fail for Cell " + (i + 1));
            }
        }

        driver.quit();
    }
}

