package test.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Table2 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://www.w3schools.com/html/html_tables.asp");


        //WebTable Handle with Findelements[But data print in row wise not cell wise]
        Thread.sleep(2000);
        List<WebElement>Table = driver.findElements(By.xpath("//table[@id='customers']//td"));

        System.out.println("No of data"+Table.size());

        for (int i=0; i<Table.size();i++)
        {
            String text = Table.get(i).getText();
            System.out.println(text);
        }


        //How to handle the HTML table - Using Relative jump
        // Find the locator for parent element i.e table tagname and then jump to table row or cell
        // //table[@id='customers']//tr    -> jump to table row
        // //table[@id='customers']//td    -> jump to table cell
        // //table[@id='customers']//tr[2]//td  -> jump to row 2 and then its all cells[all row data give]
        // //table[@id='customers']//tr[2]//td[1]  -> jump to row 2 and then on cell 1[pericular data fetch]

        // Customize locator
        // //table[@id='customers']//tr[2]//td
        //   "//table[@id='customers']//tr[" + i + "]//td"











    }
}
