package test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium6 {
    public static void main(String[] args) throws Exception{

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.flipkart.com/");
        Thread.sleep(5000);

        WebElement LoginButton = driver.findElement(By.xpath("//span[text()='Login']"));
        LoginButton.click();
        WebElement Email = driver.findElement(By.xpath("WebElement LoginButton = driver.findElement(By.xpath(\"//span[text()='Login']\"));\n" +
                "        LoginButton.click();"));
        Email.click();
        WebElement LoginData = driver.findElement(By.xpath("//input[@class='jwCbxy']"));
        WebElement Login = driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div[2]/div[2]/div/div/div[3]/div/button"));
        Login.click();

        boolean result = Login.isEnabled();
        System.out.println(result);

        if (result==false)
        {
            LoginData.sendKeys("9403494939");
        }
        Thread.sleep(5000);
        result=Login.isEnabled();
        System.out.println(result);

        if (result==true)
        {
            Login.click();
        }

















    }
}
