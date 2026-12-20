package _4Synchronization._2ExplicitWait;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class _6AlertIsPresent {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.automationwithpiyush.com/popups.html");

        driver.findElement(By.cssSelector("button[onclick='triggerConfirm()']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Wait until alert appears
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        // Get alert text
        System.out.println("Alert text: " + alert.getText());

        // Accept alert
        alert.accept();
        System.out.println("Alert accepted successfully!");

        driver.quit();
    }
}
