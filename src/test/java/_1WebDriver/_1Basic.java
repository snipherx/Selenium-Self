package _1WebDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class _1Basic {
    static void main() throws InterruptedException {
        //Load ChromeDriver
        WebDriver driver = new ChromeDriver();

        //Go to Specific WebPage
        driver.get("https://github.com/login");

        //Get Page Title
        System.out.println("Page Title : "+driver.getTitle());

        //Get Page URL
        System.out.println("Page Url : "+driver.getCurrentUrl());

        Thread.sleep(3000);
        //Close a browser window and stop server
        driver.quit();
    }
}
