package _2SearchContext_Locator.Expression.cssSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class _2ByClassName {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://www.saucedemo.com/");

        List<WebElement> userInput = driver.findElements(By.cssSelector(".form_input"));
        userInput.get(0).sendKeys("problem_user");
        userInput.get(1).sendKeys("secret_sauce");
        Thread.sleep(3000); //Only to see result for myself
        driver.findElement(By.cssSelector(".submit-button")).click();

        Thread.sleep(3000); //Only to see result for myself
        driver.quit();
    }
}
