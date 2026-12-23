package test.Shadoroot;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nested {
    //Nested shadowRoot
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        Thread.sleep(2000);

        // Grand Parent ShdowRoot - Main root, host find from driver.findElement
        WebElement shadowHost_One = driver.findElement(By.xpath("//ntp-app"));  // Find Host
        SearchContext shadowRoot_1 = shadowHost_One.getShadowRoot();  // get shadow root

        // Parent ShdowRoot - Inside shadowroot 1, host find from shadowroot_1 i.e. from SearchContext.findElement,
        WebElement shadowHost_two = shadowRoot_1.findElement(By.cssSelector("ntp-searchbox[id='searchbox']"));  // Find Host
        SearchContext shadowRoot_2 = shadowHost_two.getShadowRoot();  // get shadow root

        // Child ShdowRoot  - Inside shadowroot 2, host find from shadowroot_2 i.e. from SearchContext.findElement,
        WebElement shadowHost_Three = shadowRoot_2.findElement(By.cssSelector("cr-searchbox-input[id='input']"));  // Find Host
        SearchContext shadowRoot_3  = shadowHost_Three.getShadowRoot();  // get shadow root

        // Target WebElement - Inside shadowroot 3, elemnt find from shadowroot_3 i.e. from SearchContext.findElement,
        WebElement search =  shadowRoot_3.findElement(By.cssSelector("textarea[id='input']"));  // Find Element
        search.sendKeys("Automation");

    }
}
