package _4Synchronization._2ExplicitWait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class _2ElementToBeClickable {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://www.automationwithpiyush.com/synchronization.html");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.findElement(By.id("trigger-input")).click();

        WebElement target = driver.findElement(By.id("target-input"));
        wait.until(ExpectedConditions.elementToBeClickable(target));
        target.sendKeys("Hello World");

        Thread.sleep(3000);
        driver.quit();
    }
}
