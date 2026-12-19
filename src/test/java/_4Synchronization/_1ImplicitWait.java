package _4Synchronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class _1ImplicitWait {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        //Implicit Wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.findElement(By.cssSelector("input[name=\"username\"]")).sendKeys("Admin");
        driver.findElement(By.cssSelector("input[type=\"password\"]")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type=\"submit\"]")).click();

        Thread.sleep(3000);
        driver.quit();
    }
}
