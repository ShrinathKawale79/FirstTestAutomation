package Self;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetDemo {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(2000);

        WebElement Username = driver.findElement(By.cssSelector("input[name='username']"));
        Username.sendKeys("Admin");

        WebElement Password = driver.findElement(By.cssSelector("input[name='password']"));
        Password.sendKeys("admin123");

        WebElement Login = driver.findElement(By.cssSelector("button[type='submit']"));
        Login.click();
        Thread.sleep(2000);

        WebElement Myinfo = driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[6]"));
        Myinfo.click();
        Thread.sleep(2000);
        //gettext & getAttribute

        WebElement Personalinfo = driver.findElement(By.cssSelector("a[class='orangehrm-tabs-item --active']"));
        WebElement Firstname = driver.findElement(By.cssSelector("input[name='firstName']"));

        String Personalinfotext = Personalinfo.getText();
        System.out.println(Personalinfotext);

        String FirstnameValue = Firstname.getAttribute("placeholder");
        System.out.println(FirstnameValue);

        System.out.println("=================================");

        //getCssValue
        WebElement Personaltabdetail = driver.findElement(By.xpath("//button[@type='submit']"));

        String backgroundcolour = Personaltabdetail.getCssValue("background-color");
        String Colour = Personaltabdetail.getCssValue("color");
        String Fontsize = Personaltabdetail.getCssValue("font-size");



        System.out.println("backgroundcolour="+backgroundcolour);
        System.out.println("Colour="+Colour);
        System.out.println("Fontsize="+Fontsize);










    }
}
