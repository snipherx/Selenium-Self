package _1WebDriver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class _2ManageMethod {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://github.com/login");

        //Store driver.manage().window() reference in Window
        WebDriver.Window win = driver.manage().window();

        //Maximize WebPage
        win.maximize();
        Thread.sleep(1000);

        //Similarly we use it for minimize and fullScreen

        //For Size(Width,Height)
        Dimension size = win.getSize();
        System.out.println("Dimension = "+size);
        System.out.println("Height = "+size.getHeight());
        System.out.println("Width = "+size.getWidth());

        //Set Size
        Dimension newSize;
        win.setSize(new Dimension(900,600));
        newSize = win.getSize();
        System.out.println("New Height = "+newSize.getHeight());
        System.out.println("New Width = "+newSize.getWidth());

        //For Position
        Point position = win.getPosition();
        System.out.println("Position = "+position);
        System.out.println("X-axis = "+position.getX());
        System.out.println("Y-axis = "+position.getY());

        //Set Position
        Point newPosition;
        win.setPosition(new Point(1000,2000));
        newPosition = win.getPosition();
        System.out.println("New X-axis : "+newPosition.getX());
        System.out.println("New Y-axis : "+newPosition.getY());

        Thread.sleep(3000);
        driver.quit();
    }
}
