package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class T2_Select_Dropdown_Xpath_Text {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to mortgage calculator homepage
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(2500);

        //select december from start month dropdown
        driver.findElement(By.xpath("//*[contains(@name,'start_month')]")).click();
        driver.findElement(By.xpath("//*[text()='Dec']")).click();

        //to prevent exit code loading issue use driver.quit

        //close the driver
        driver.quit();

    }//end of main
}//end of class
