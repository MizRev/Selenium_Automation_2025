package Day8_102825;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class T3_Handling_Tabs {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing homepage
        driver.navigate().to("https://www.fideliscare.org");

        //wait few seconds to normalize speed
        Thread.sleep(2500);

        //click on shop for plan
        driver.findElements(By.xpath("//*[text()='Shop For a Plan']")).get(0).click();

        Thread.sleep(2000);

        //click on second shop for a plan
        driver.findElements(By.xpath("//*[text()='Shop for a Plan']")).get(0).click();

        //you must scroll to the element before clicking on it
        //call the scroll method
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        //scroll by text before the search link
        WebElement element = driver.findElement(By.xpath("//*[contains(text(),'Search for a medical professional')]"));
        jse.executeScript("arguments[0].scrollIntoView(true);",element);

        //click on search link
        driver.findElements(By.xpath("//*[contains(text(),'Search')]")).get(5).click();

        //store tabs in an array
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

        //switch to the new tab
        driver.switchTo().window(tabs.get(1));

        //enter a zipcode on tab 2 search field
        driver.findElement(By.id("searchLocation")).sendKeys("11218");



    }//end of main
}//end of class
