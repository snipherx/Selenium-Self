package _1WebDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class _3NevigateMethod {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.zomato.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);

        WebDriver.Navigation navigation = driver.navigate();

        //Navigate to another site
        navigation.to("https://www.amazon.in/");
        Thread.sleep(2000);

        //To go back to previous WebPage
        navigation.back();
        Thread.sleep(2000);

        //To fo forward
        navigation.forward();
        Thread.sleep(2000);

        //To refresh WebPage
        navigation.refresh();

        Thread.sleep(3000);
        driver.quit();
    }
}
