package Day11_111025;

import Reuseable_Methods.Static_Methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_Void_Method {
    public static void main(String[] args) {

        //set up your webdriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing home
        driver.navigate().to("https://www.bing.com");

        //enter a keyword on bing search field
        Static_Methods.sendKeysMethod(driver,"//*[@name='q']","Cars","Search Field");
        //click on search icon
        Static_Methods.clickMethod(driver,"//*[@id='search_icon']","Search Icon");

    }//end of main
}//end of class
