// Start learning after locator
package _1WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class _4ImplicitWait {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //Wait for Page Loading
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        /*
        Implicit Wait(Global Wait):-
        1. Without any condition.
        2. Global Wait -> declare once
        3. Synchronize findElement() and findElements()
        4. default wait -> 500ms
         */
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        //go to WebPage
        driver.get("https://github.com/login");

        //Locate Element
        WebElement userName = driver.findElement(By.id("login_field"));
        userName.sendKeys("snipherx");
        WebElement pwd = driver.findElement(By.id("password"));
        pwd.sendKeys("Password");

        Thread.sleep(2000);
        driver.quit();
    }
}
