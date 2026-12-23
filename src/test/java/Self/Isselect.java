package Self;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Isselect {


        public static void main(String[] args) throws InterruptedException {


            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            Thread.sleep(3000);
            // WebElement - It's an interface used to perform the action on web-element present on the browser/application

            WebElement username = driver.findElement(By.cssSelector("input[name='username']"));
            username.sendKeys("Admin");

            WebElement password = driver.findElement(By.cssSelector("input[name='password']"));
            password.sendKeys("admin123");

            WebElement login = driver.findElement(By.cssSelector("button[type='submit']"));
            login.click();
            Thread.sleep(5000);

            WebElement myInfo = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[6]"));
            myInfo.click();
            Thread.sleep(5000);

            WebElement maleCheckButton = driver.findElement(By.xpath("(//input[@type='radio'])[1]"));
            // maleCheckButton.click();

            boolean result = maleCheckButton.isSelected() ;

            if(result==true)
            {
                System.out.println("Male radio button is slected");
                System.out.println("Test Pass");
            }
            else
            {
                System.out.println("Test Failed");
            }

            Thread.sleep(5000);

            WebElement femaleCheckButton = driver.findElement(By.xpath("(//input[@type='radio'])[2]"));
            // femaleCheckButton.click();

            result = femaleCheckButton.isSelected() ;

            if(result==false)
            {
                System.out.println("Female radio button is not selected");
                System.out.println("Test Pass");
            }
            else
            {
                System.out.println("Test Failed");
            }

            WebElement adminPage = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[1]"));
            adminPage.click();
            Thread.sleep(5000);

            WebElement selectAdmin = driver.findElement(By.xpath("(//i[@class='oxd-icon bi-check oxd-checkbox-input-icon'])[3]"));
            // selectAdmin.click();

            result = selectAdmin.isSelected(); // false

            if(result == true)
            {
                System.out.println("It is already selcted");
            }
            else
            {
                selectAdmin.click();
            }
            Thread.sleep(5000);

            result = selectAdmin.isSelected(); // true..
            // OR
            if(result == false)
            {
                selectAdmin.click();
            }
            Thread.sleep(5000);

            result = selectAdmin.isSelected(); // true

            System.out.println("====================================");
            // Or
            if( ! (result == true) )
            {
                selectAdmin.click();
            }
            Thread.sleep(5000);

            result = selectAdmin.isSelected(); // true
            // Or
            if( result != true )
            {
                selectAdmin.click();
            }






        }}