package test.Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Table1 {


    public class Table {


        public static void main(String[] args) throws InterruptedException{

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.w3schools.com/html/html_tables.asp");
            Thread.sleep(5000);

            Thread.sleep(2000);
            WebElement Table = driver.findElement(By.xpath("(//table[@id='customers']//td)[9]"));
            System.out.println(Table.getText());


            //Note:-Dynamic locator can be crate to perform operation on perticular webelement
            //get the text,Attribute or other operation can perform

        }

    }

}
