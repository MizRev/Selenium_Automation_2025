package ActionItem;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automation_Xpath_Relative_GetText_Ai02 {
    public static void main(String[] args) throws InterruptedException {

        //initialize and define webDriver
        WebDriver driver = new ChromeDriver();

        //navigate to url to open driver, and maximize
        driver.navigate().to("https://search.brave.com");
        driver.manage().window().maximize(); //optional

        //Enter a sport on search box
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id='searchbox']")).sendKeys("soccer");

        //click on search icon
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id='submit-button']")).submit();

        //capture search banner and print
        Thread.sleep(2000);
        String results = driver.findElement(By.xpath("//*[@id='info-banners']")).getText();
        System.out.println("The banner says: " + results);

        //quit the session
        driver.quit();

    }//end of main
}//end of class
