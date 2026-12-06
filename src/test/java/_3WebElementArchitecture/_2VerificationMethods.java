package _3WebElementArchitecture;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class _2VerificationMethods {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://testkru.com/Elements/TextFields?utm_source=chatgpt.com");

        //Verification - isDisplayed()
        WebElement checkVisibility = driver.findElement(By.cssSelector("input[name=\"invisibleField\"]"));
        if (checkVisibility.isDisplayed())
        {
            System.out.println("Element is visible");
        }
        else
        {
            System.out.println("Element is not visible");
        }

        //Verification - isEnabled
        WebElement checkEnabled = driver.findElement(By.cssSelector("input[name=\"disabledField\"]"));
        if(checkEnabled.isEnabled())
        {
            System.out.println("Element is enabled");
        }
        else {
            System.out.println("Element is not enabled");
        }

        //Verification - isSelected
        driver.navigate().to("https://testkru.com/Elements/RadioButtons");
        WebElement checkSelected = driver.findElement(By.cssSelector("#firstSelect1"));
        if (checkSelected.isSelected())
        {
            System.out.println("Radio button is selected");
        }
        else
        {
            System.out.println("Radio button is not selected");
        }

        Thread.sleep(2000);
        driver.quit();
    }
}
