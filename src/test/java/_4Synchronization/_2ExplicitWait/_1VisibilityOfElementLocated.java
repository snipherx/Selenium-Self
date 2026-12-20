package _4Synchronization._2ExplicitWait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class _1VisibilityOfElementLocated {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://www.automationwithpiyush.com/synchronization.html");

        //Explicit Wait
        WebDriverWait wait = new  WebDriverWait(driver,Duration.ofSeconds(15));

        //visibilityOfElementLocated()
        driver.findElement(By.cssSelector("#btn-visibility")).click();
        WebElement visibleBox = driver.findElement(By.cssSelector("#hidden-box"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#hidden-box")));
        if(visibleBox.isDisplayed())
        {
            System.out.println("Text is Visible = "+visibleBox.getText());
        }
        else
        {
            System.out.println("Not Visible");
        }

        Thread.sleep(3000);
        driver.quit();

    }
}
