package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class T1_Select_by_Text_Value_Index {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to mortgage calculator homepage
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(2500);

        //select december from start month dropdown
        WebElement strMonth = driver.findElement(By.xpath("//*[contains(@name,'start_month')]"));
        Select dropDown = new Select(strMonth);
        //select by visible text
        dropDown.selectByVisibleText("Dec");
        //select by index
        //dropDown.selectByIndex(11);
        //select by value
        //dropDown.selectByValue("12");

        //close the driver
       // driver.quit();

    }//end of main
}//end of class
