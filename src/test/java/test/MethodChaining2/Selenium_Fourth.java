package test.MethodChaining2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_Fourth {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        WebElement username =driver.findElement(By.cssSelector("input[name='username']"));
        username.sendKeys("Admin");

        WebElement Password =driver.findElement(By.cssSelector("input[name='password']"));
        Password.sendKeys("admin123");


        WebElement Login =driver.findElement(By.cssSelector("button[type='submit']"));
        Login.click();
        Thread.sleep(5000);

        WebElement Myinfo = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[6]"));
        Myinfo.click();
        Thread.sleep(5000);


        WebElement MaleCheckButton = driver.findElement(By.xpath("(//input[@type='radio'])[1]"));
       // MaleCheckButton.click();
        Thread.sleep(5000);
        boolean result = MaleCheckButton.isSelected();
        if (result==true)
        {
            System.out.println("Select male button");
            System.out.println("Test Pass");
        }
        else
        {
            MaleCheckButton.click();
        }

        Thread.sleep(5000);

        WebElement FemaleCheckButton = driver.findElement(By.xpath("(//input[@type='radio'])[2]"));
        // FemaleCheckButton.click();
        Thread.sleep(5000);
        boolean results =FemaleCheckButton.isSelected();

        if (results==false)
        {
            System.out.println("Select female Radiobutton not select");
            System.out.println("Test Pass");
        }
        else
        {
            System.out.println("Test failed");
        }
Thread.sleep(5000);

        WebElement Admin = driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']"));
       Admin.click();
        Thread.sleep(5000);


        WebElement SelectAdmin = driver.findElement(By.xpath("(//input[@type='checkbox'])[6]"));
       // SelectAdmin.click();

result=SelectAdmin.isSelected();


if (result==true)
{
    System.out.println("it is Alrady Selected");
    System.out.println("test done");
}
else
{
    SelectAdmin.click();
}
result=SelectAdmin.isSelected();
Thread.sleep(5000);

//or

        if (!result==true)
        {
            SelectAdmin.click();
        }

        Thread.sleep(5000);

driver.quit();




    }
}
