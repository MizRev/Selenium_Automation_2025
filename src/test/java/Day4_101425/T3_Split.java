package Day4_101425;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T3_Split {
    public static void main(String[] args) throws InterruptedException {
        //initialize and define webDriver
        WebDriver driver = new ChromeDriver();

        //navigate to url to open driver
        driver.navigate().to("https://www.bing.com");

        driver.manage().window().maximize(); //optional

        //Wait three seconds before closing browser
        Thread.sleep(3000);

        //enter sports on search field
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("basketball");

        //click on search icon
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id='search_icon']")).click();

        Thread.sleep(2000);

        //capture search results and print
        String results = driver.findElement(By.xpath("//*[@id='b_tween_searchResults']")).getText();
        System.out.println("Result is: " + results);

        //print only the search number from the results
        String[] arrayMessage = results.split(" ");
        System.out.println("Search number is " + arrayMessage[1]);

        //quit the session
        driver.quit();


    }//end of main
}//end of class
