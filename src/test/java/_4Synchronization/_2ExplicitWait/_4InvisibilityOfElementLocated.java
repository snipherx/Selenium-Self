package _4Synchronization._2ExplicitWait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class _4InvisibilityOfElementLocated {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

        driver.findElement(By.xpath("//button[text()='Start']")).click();

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
        //invisibilityOfElementLocated returns boolean
        if(wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loading"))))
        {
            System.out.println("Loading successful");
        }
        else {
            System.out.println("Loading Fail");
        }

        driver.quit();
    }
}
