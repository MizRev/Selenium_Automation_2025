package Day6_102125;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T4_Find_Elements {
    public static void main(String[] args) throws InterruptedException {

        //ChromeOptions is a command in selenium that utilizes some preconditions for your Chrome browser/driver

        //initialize the ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //add maximized argument to ChromeOptions
        options.addArguments("start-maximized");
        //add incognito argument to ChromeOptions
        options.addArguments("incognito");
        //add headless argument to ChromeOptions
        options.addArguments("headless");

        //define the webdriver with chrome options
        WebDriver driver = new ChromeDriver(options);

        //navigate to bing home page
        System.out.println("Navigate to UHC home page");
        driver.navigate().to("https://www.uhc.com");

        Thread.sleep(3000);

        //click on shop insurance link
        driver.findElement(By.xpath("//*[text()='Shop insurance']")).click();

        Thread.sleep(2000);

        //click on health Insurance plans  link
        driver.findElements(By.xpath("//*[text()='Health insurance plans']")).get(2).click();


    }// end of main
}// end of class
