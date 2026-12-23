package test.Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
public class Table3 {
//All table print by Rowwise/cellwise
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.w3schools.com/html/html_tables.asp");

        // Total rows (row 1 is the header, so data starts from row 2)
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='customers']//tr"));//row


        for (int i = 2; i <= rows.size(); i++)
        {
            List<WebElement> cells = driver.findElements(By.xpath("//table[@id='customers']//tr[" + i + "]//td"));//custmise locator

            for (WebElement cell : cells)
            {
                System.out.print(cell.getText() + ",");
            }
            System.out.println();
        }


    }
}