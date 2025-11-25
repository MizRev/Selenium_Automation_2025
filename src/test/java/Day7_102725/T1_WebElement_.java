package Day7_102725;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_WebElement_ {
    public static void main(String[] args) throws InterruptedException {

        //set up chrome options to maximize and incognito
        //define the web driver you will be using
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");
        WebDriver driver = new ChromeDriver(options);

        //navigate to mlcalc homepage
        driver.navigate().to("https://www.mlcalc.com");

        //wait few seconds to normalize speed
        Thread.sleep(3000);

        //clear then enter new purchase price
        WebElement pPrice = driver.findElement(By.xpath("//*[@id='ma']"));
        //clear the existing price
        pPrice.clear();
        //enter new price
        pPrice.sendKeys("450000");



    }//end of main
}//end of class
