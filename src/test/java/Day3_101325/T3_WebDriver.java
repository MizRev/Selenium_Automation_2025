package Day3_101325;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T3_WebDriver {
    public static void main(String[] args) throws InterruptedException {

        //set up your webdriver to use specific browser
        WebDriver driver = new ChromeDriver();

        //step 2; navigate to url to open your browser
        driver.navigate().to("chrome://whats-new/");

        //step 3: maximize the driver/browser
        driver.manage().window().maximize();

        //wait 5 seconds before closing
        Thread.sleep(5000);

        //step 4: close the browser/driver
        driver.close();

    }//end of main
}//end of class
