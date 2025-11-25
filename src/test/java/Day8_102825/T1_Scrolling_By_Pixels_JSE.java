package Day8_102825;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_Scrolling_By_Pixels_JSE {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing homepage
        driver.navigate().to("https://www.mortgagecalculator.org");

        Thread.sleep(2500);

        //call the scroll method
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        //scroll towards the bottom of the page with 400 pixels
        jse.executeScript("scroll(0,500)");

        Thread.sleep(2000); //pause for your view

        //scroll back up to the top of the page
        jse.executeScript("scroll(0,-500)");

    }//end of main
}//end of class
