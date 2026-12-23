package test.Table;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.IOException;

public class Table4 {
    // Task 2 - Get the cell data from HTML table and validate it with the Excelsheet
        public static void main(String[] args) throws IOException {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.w3schools.com/html/html_tables.asp");

            String path = "C:/Users/Shrinath/Desktop/Table.xlsx";   // file path
            FileInputStream file = new FileInputStream(path);

            // Actual data (HTML table, row 2, cell 1)
            String actual = driver.findElement(By.xpath("//table[@id='customers']//tr[2]//td[1]")).getText();

            // Expected data (Excel, Sheet1, row 1, cell 0)
            String expected = WorkbookFactory.create(file).getSheet("Sheet1").getRow(0).getCell(0).getStringCellValue();

            System.out.println("Actual   : " + actual);
            System.out.println("Expected : " + expected);

            if (actual.equals(expected))
            {
                System.out.println("Test Pass for Cell 1");
            }
            else
            {
                System.out.println("Test Fail for Cell 1");
            }

            driver.quit();
        }
    }

