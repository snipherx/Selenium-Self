package _3WebElementArchitecture;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class _3GetterMethods {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://www.sreenidhirajakrishnan.com/practice");

        //Getter - getTagName() & getCssValue() & visibleText()
        WebElement singleClickButton = driver.findElement(By.cssSelector("#single-click-btn"));

        //visibleText()
        System.out.println("Visible text of button = "+singleClickButton.getText());

        //getTagName()
        System.out.println("Single click TagName = "+singleClickButton.getTagName());

        //getCssValue
        System.out.println("Single click CssValue color of button = "+singleClickButton.getCssValue("color"));
        System.out.println("Single click CssValue background-color of button = "+singleClickButton.getCssValue("background-color"));
        System.out.println("Single click CssValue font-size of button = "+singleClickButton.getCssValue("font-size"));
        System.out.println("Single click CssValue font-family of button = "+singleClickButton.getCssValue("font-family"));

        //Getter - getAttribute()
        System.out.println("Id attribute value of single click = "+singleClickButton.getAttribute("id"));
        System.out.println("Class attribute value of single click = "+singleClickButton.getAttribute("class"));

        //Getter - getSize()
        Dimension size = singleClickButton.getSize();
        System.out.println();
        System.out.println("Width Single Click = "+size.getWidth()+" px");
        System.out.println("Height Single Click = "+size.getHeight()+" px");

        //Getter - getLocation
        Point location = singleClickButton.getLocation();
        System.out.println();
        System.out.println("X-coordinates of Single Click = "+location.getX());
        System.out.println("Y-coordinates of Single Click = "+location.getY());

        //Getter - getRect() #For both Size & Location
        Rectangle rect = singleClickButton.getRect();
        System.out.println();
        System.out.println("Width Single Click = "+rect.getWidth()+" px");
        System.out.println("Height Single Click = "+rect.getHeight()+" px");
        System.out.println("X-coordinates of Single Click = "+rect.getX());
        System.out.println("Y-coordinates of Single Click = "+rect.getY());


        Thread.sleep(1000);
        driver.quit();
    }
}
