package _2SearchContext_Locator.Direct;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class _5ByClassName {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://opensource-demo.orangehrmlive.com/?utm_source=chatgpt.com");
        Thread.sleep(2000); //Only to see result for myself

        //Locate by Class Name
        List<WebElement> inputFields = driver.findElements(By.className("oxd-input"));
        inputFields.get(0).sendKeys("Admin"); //UserName
        inputFields.get(1).sendKeys("admin123"); //Password
        Thread.sleep(2000); //Only to see result for myself
        driver.findElement(By.className("oxd-button")).click();

        Thread.sleep(5000); //Only to see result for myself
        driver.quit();

    }
}
