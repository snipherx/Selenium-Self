package _2SearchContext_Locator.Expression.cssSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class _4ByParentChild {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.cssSelector(".form_group > #user-name")).sendKeys("problem_user");
        driver.findElement(By.cssSelector(".form_group > [aria-label=\"Password\"]")).sendKeys("secret_sauce");
        Thread.sleep(3000); //Only to see result for myself
        driver.findElement(By.cssSelector("[aria-label=\"Login\"] > #login-button")).click();

        Thread.sleep(3000); //Only to see result for myself
        driver.quit();
    }
}
