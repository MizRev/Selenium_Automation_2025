package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

import static Reuseable_Methods.Static_Methods.*;

public class T3_ {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        ArrayList<String> Cities = new ArrayList<>();
        Cities.add("Avenel, NJ");
        Cities.add("Elizabeth, NJ");
        Cities.add("Linden, NJ");

        for (int i = 0; i < Cities.size(); i++) {

            //navigate to northfield bank homepage
            driver.navigate().to("https://www.enorthfield.com");

            //click find a branch at top of the page
            clickMethod(driver, "//*[text()='Find a Branch']", "find a branch");

            Thread.sleep(3000);

            //scroll into view branch locations
            scrElmt(driver, "//*[text()='Home']", "branch locations");

            Thread.sleep(2000);

            //loop through each city from cities array list.
//           driver.findElement(By.xpath("//*[@id='ddlCity-button']")).click();
//           driver.findElement(By.xpath("//*[text()='Cities.get(i)']")).click();

           selVisText(driver, "//*[@id='ddlCity-button']", Cities.get(i), "cities");



            Thread.sleep(2000);
        }//end of for loop

        driver.quit();
    }//end of main
}
