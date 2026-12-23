package test;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumSecound {

    public static void main(String[] args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazone.com");
        Thread.sleep(5000);



        //3.getTitle -it is used to get the title of the page current the browser

      //  String title = driver.getTitle();
       // System.out.println(title);

        //4.getCurrentUrl- it is used to get the current url prest in browser

       // String url = driver.getCurrentUrl();
        //System.out.println(url);

//5.maximize & minimize

        //1.maxmize -full the screen

       // driver.manage().window().minimize();//hide the browser screen
       // driver.manage().window().maximize();//full the browser screen

        System.out.println("==================================");
//6.change the browser size

        //Dimension d = new Dimension(300,600);
       // driver.manage().window().setSize(d);
       // Thread.sleep(5000);

        //7.change position of
        Point p = new Point(100,50);
        driver.manage().window().setPosition(p);

    }
}
