package Day8_102825;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_Scroll_by_WebElement {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing homepage
        driver.navigate().to("https://www.mortgagecalculator.org");

        Thread.sleep(2500);

        //call the scroll method
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        //scroll by view loan breakdown to see entire calculator section
        WebElement viewLoan = driver.findElement(By.xpath("//*[@id='toggle_pie']"));
        jse.executeScript("arguments[0].scrollIntoView(true);",viewLoan);

        //*[@aria-label='Hide filters']

        Thread.sleep(2500); //pause for your view

        //scroll by mortgage calculator logo to go back to the top of the page
        WebElement mlCalcText = driver.findElements(By.xpath("//*[text()='Mortgage Calculator']")).get(1);
        jse.executeScript("arguments[0].scrollIntoView(true);",mlCalcText);



    }//end of main
}//end of class
