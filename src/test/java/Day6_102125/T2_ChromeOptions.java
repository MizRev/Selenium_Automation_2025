package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T2_ChromeOptions {
    public static void main(String[] args) {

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
        System.out.println("Navigate to Bing home page");
        driver.navigate().to("https://www.bing.com");


        //add driver.quit to terminate your session instantly
        driver.quit();

    }// end of main
}// end of class
