package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CBCT {

  //pass object of any browser class in argument and use the same script
  //common code/script used in different browser

  void script (WebDriver driver)throws InterruptedException
  {
      driver.get("https://www.flipkart.com/");
      String title=driver.getTitle();
      String url =driver.getCurrentUrl();
      Thread.sleep(5000);//delay 5sec
      driver.quit();
  }

  //Note:-cant use same script with multiple browser
    //Duplicate code i.e. code inside method is duplicate

    void script_1 (ChromeDriver driver)throws InterruptedException
    {
        driver.get("https://www.flipkart.com/");
        String title=driver.getTitle();
        String url =driver.getCurrentUrl();
        Thread.sleep(5000);
        driver.quit();
    }

    void script_2 (EdgeDriver driver)throws InterruptedException
    {
        driver.get("https://www.flipkart.com/");
        String title=driver.getTitle();
        String url =driver.getCurrentUrl();
        Thread.sleep(5000);
        driver.quit();
    }

    void script_3 (FirefoxDriver driver)throws InterruptedException
    {
        driver.get("https://www.flipkart.com/");
        String title=driver.getTitle();
        String url =driver.getCurrentUrl();
        driver.navigate().back();
        driver.navigate().refresh();
        Thread.sleep(10000);
        driver.quit();
    }

    public static void main(String[] args) throws InterruptedException{

        //CBCT using Up casting

        CBCT x = new CBCT();
        x.script(new ChromeDriver());
        x.script(new EdgeDriver());
        x.script(new FirefoxDriver());


    }}


