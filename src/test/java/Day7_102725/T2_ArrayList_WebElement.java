package Day7_102725;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class T2_ArrayList_WebElement {
    public static void main(String[] args) throws InterruptedException {

        //set up chrome options to maximize and incognito
        //define the web driver you will be using

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing homepage
        driver.navigate().to("https://www.bing.com");

        //wait few seconds to normalize speed
        Thread.sleep(3000);

        // store all links into an ArrayList WebElement to click on index for shopping 4th
        ArrayList<WebElement> links = new ArrayList<>(driver.findElements(org.openqa.selenium.By.xpath("//*[@role='menuitem']")));

        //click on shopping link
        links.get(3).click();

    }//end of main
}//end of class
