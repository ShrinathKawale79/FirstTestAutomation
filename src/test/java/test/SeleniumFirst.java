package test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumFirst {

    public static void main(String[] args) throws InterruptedException{
        System.out.println("test");
//1.get method..used to open the URL in the browser /[single or multiple] open in seprate browser
        WebDriver driver = new ChromeDriver();
        WebDriver driver_1 = new ChromeDriver();
        driver.get("https://www.selenium.dev/");
         Thread.sleep(3000);//5 sec delay
       // driver.get("https://www.facebook.com/");
       // driver_1.get("https://www.amazone.com/");

        //2.Navigate()..
        //1st which url we navigate enter url by using this syntax
      //  driver.navigate().to("https://www.selenium.dev/");

       // driver.navigate().back();
       // Thread.sleep(1000);//5 sec delay


       // driver.navigate().forward();
       // Thread.sleep(3000);//5 sec delay


      //  driver.navigate().refresh();
      //  Thread.sleep(5000);//5 sec delay

        //3.get title-it is used to get the title of the page present the browser

       String title = driver.getTitle();
        System.out.println(title);

        //4.getcuurentUrl-it is used to get current url prest in the  browser

        String Url = driver.getCurrentUrl();
        System.out.println(Url);



    }
}
