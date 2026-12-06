package _2SearchContext_Locator.Expression.Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class _4ByContain {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.findElement(By.xpath("//input[contains(@name,'user')]")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[contains(@placeholder,'Pass')]")).sendKeys("admin123");
        Thread.sleep(3000); //Only to see result for myself
        driver.findElement(By.xpath("//button[contains(@type , 'sub')]")).click();

        Thread.sleep(3000); //Only to see result for myself
        driver.quit();
    }
}