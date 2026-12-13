package _2SearchContext_Locator.Expression.Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class _5ByStartWithAndNormalizeSpace {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.findElement(By.xpath("//input[starts-with(@name,'user')]")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[starts-with(@name,'pass')]")).sendKeys("admin123");

        /* "." is the string-value of the whole element (all descendant text combined),
           unlike text(), which only checks the first text node. Use it when the element
           may contain comments, whitespace nodes, or nested tags (e.g. Vue-rendered buttons).
        */
        driver.findElement(By.xpath("//button[starts-with(normalize-space(.),'Log')]")).click();

        Thread.sleep(3000);
        driver.quit();
    }
}
