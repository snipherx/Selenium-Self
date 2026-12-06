package _2SearchContext_Locator.Direct;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class _4ByPartialLinkText {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demoqa.com/books");
        Thread.sleep(2000); //Only to see result for myself

        //Locate by Partial LinkText
        driver.findElement(By.partialLinkText("JavaScript Design")).click();

        Thread.sleep(3000); //Only to see result for myself
        driver.quit();
    }
}
