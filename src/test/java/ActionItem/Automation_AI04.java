package ActionItem;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class Automation_AI04 {
    public static void main(String[] args) throws InterruptedException {

        //Create an ArrayList for zipCode's 33311, 33312, and 33065
        ArrayList<String> zipCodeArrayList = new ArrayList<>();
        zipCodeArrayList.add("33311");
        zipCodeArrayList.add("33312");
        zipCodeArrayList.add("33065");

        //set up chrome options to incognito
        ChromeOptions options = new ChromeOptions();
        options.addArguments("incognito");

        //define the WebDriver
        WebDriver driver = new ChromeDriver();

        //Loop through each zip code in the ArrayList on weightwatchers.com
        for(int i = 0; i < zipCodeArrayList.size(); i++) {
            //navigate to weightwatchers home page
            driver.navigate().to("https://www.weightwatchers.com");

            //maximize the browser
            driver.manage().window().maximize();
            //set incognito mode

            Thread.sleep(2000);

            //click on find a workshop
            driver.findElement(  //*[text()='Find a Workshop']
                    By.xpath("//*[text()='Find a Workshop']")).click();

            Thread.sleep(2000);
            //clear then enter zip code from ArrayList in search field
            driver.findElement(By.xpath("//*[@id='location-search']")).clear();

            //store locator as a WebElement variable
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

            //enter zip code from ArrayList in search field
            driver.findElement(By.xpath("//*[@id='location-search']")).sendKeys(zipCodeArrayList.get(i));

            //click on search icon
            driver.findElement(By.xpath("//*[@type='submit']")).submit();

            Thread.sleep(2000);

            //store links with common property as an WebElement ArrayList
            ArrayList<WebElement> links = new ArrayList<>(driver.findElements(org.openqa.selenium.By.xpath("//*[@class='container-k2b9Z']")));

            //call the scroll method
            JavascriptExecutor jse = (JavascriptExecutor) driver;

            //scroll to view first search result
            WebElement filters = driver.findElement(By.xpath("//*[@class='showHideFilters-XPYCU']"));
            jse.executeScript("arguments[0].scrollIntoView(true);", filters);
            //*[@class='infoContainer-SM1i_']

            //click on first search result
            links.get(0).click();

            Thread.sleep(2000);

            //capture the full address of the first search result and print it out
           String results = driver.findElement(By.xpath("//*[@class='infoContainer-SM1i_']")).getText();
            System.out.println("The address is: " + results);

            //scroll into web element contains text for workshop schedule
            WebElement iPwS = driver.findElement(By.xpath("//*[@class='title-UbUc9']"));
            jse.executeScript("arguments[0].scrollIntoView(true);", iPwS);

            //capture workshop schedule and print it out
            String iPws = driver.findElement(By.xpath("//*[@id='studioWorkshopSchedule']")).getText();
            System.out.println(iPws);

        }//end of for loop

        //quit the driver
        driver.quit();

    }//end of main
}//end of class
