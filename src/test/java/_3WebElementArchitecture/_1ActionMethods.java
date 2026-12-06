package _3WebElementArchitecture;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class _1ActionMethods {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://www.webdriveruniversity.com/Contact-Us/contactus.html?utm_source=chatgpt.com");

        //Action - sendkeys()
        driver.findElement(By.cssSelector("input[name=\"first_name\"]")).sendKeys("John");
        WebElement lastName = driver.findElement(By.cssSelector("input[name=\"last_name\"]"));
        lastName.sendKeys("Kumar");
        Thread.sleep(5000);
        //Action - clear()
        lastName.clear();
        Thread.sleep(5000);
        lastName.sendKeys("Wick");
        driver.findElement(By.cssSelector("input[name=\"email\"]")).sendKeys("example@gmail.com");
        driver.findElement(By.cssSelector("textarea[name=\"message\"]")).sendKeys("testing script");
        //Action - click()
        driver.findElement(By.cssSelector("input[class=\"contact_button\"]")).click();

        driver.findElement(By.cssSelector("input[name=\"first_name\"]")).sendKeys("John");
//        WebElement lastName = driver.findElement(By.cssSelector("input[name=\"last_name\"]"));
        lastName.sendKeys("Kumar");
        //Action - clear()
        lastName.clear();
        lastName.sendKeys("Wick");
        driver.findElement(By.cssSelector("input[name=\"email\"]")).sendKeys("example@gmail.com");
        driver.findElement(By.cssSelector("textarea[name=\"message\"]")).sendKeys("testing script");
        //Action - submit()
        driver.findElement(By.cssSelector("input[type=\"submit\"]")).submit();

        Thread.sleep(5000);
        driver.quit();

    }
}
