package _2SearchContext_Locator.Expression.cssSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class _3ByAttributeNameAndValue {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.cssSelector("[aria-label=\"Username\"]")).sendKeys("problem_user");
        driver.findElement(By.cssSelector("[aria-label=\"Password\"]")).sendKeys("secret_sauce");
        Thread.sleep(3000); //Only to see result for myself
        driver.findElement(By.cssSelector("[type=\"submit\"]")).click();

        Thread.sleep(3000); //Only to see result for myself
        driver.quit();
    }
}
