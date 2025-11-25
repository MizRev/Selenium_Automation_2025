package Northfield_Bank;

import Reuseable_Methods.Annotation_Methods;
import Reuseable_Methods.Static_Methods_Logger;
import Reuseable_Methods.Static_Methods_Logger;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static Reuseable_Methods.Static_Methods.clickMethod;
import static Reuseable_Methods.Static_Methods.swTabIn;
import static Reuseable_Methods.Static_Methods_Logger.*;

public class Personal_Functions extends Annotation_Methods {

    @Test(priority = 1)
    public void searchResultsZelle() throws InterruptedException {

        //navigate to northfield bank homepage
        driver.navigate().to("https://www.enorthfield.com");

        Thread.sleep(2000);

        //click customer service tab
        Static_Methods_Logger.clickMethod(driver, "//*[text()='Customer Service']", "customer service tab", logger );

        scrElmt(driver,"//*[text()='Home']", "home link", logger);

        //type zelle in search field
        sendKeysMethod(driver, "//*[@placeholder='Search help topics']", "zelle", "search field", logger );

        //Thread.sleep(5000);

        //click search icon
        Static_Methods_Logger.clickMethod(driver, "//*[@value='Go']", "search icon", logger );

        //capture search results text
        String results = Static_Methods_Logger.getTextMethod(driver, "//*[@class='leftwrap']", "search results for zelle", logger );
        System.out.println("Search results for zelle captured " + results);
        logger.log(com.relevantcodes.extentreports.LogStatus.INFO, "Zelle search result" + results);

    }//end of searchResultsZelle test

    @Test(priority = 2)
    public void depositRatesPage() throws InterruptedException {
        //navigate to northfield bank homepage
        driver.navigate().to("https://www.enorthfield.com");

        Thread.sleep(2000);

        //click personal tab
        Static_Methods_Logger.clickMethod(driver, "//*[text()='Personal']", "personal tab", logger );

        //click on compare accounts link
        Static_Methods_Logger.clickMethod(driver, "//*[text()='Compare Accounts']", "compare accounts link", logger );

        //scroll to features
        scrElmt(driver,"//*[text()='Features']", "features", logger);

        //capture info message for Premium Interest Checking/ Pays Interest

        String results = Static_Methods_Logger.getTextMethod(driver, "//*[contains(text(),'Higher')]", "info table result", logger );
        System.out.println("Premium Interest Checking/ Pays Interest: " + results);
        logger.log(com.relevantcodes.extentreports.LogStatus.INFO, "Premium Interest Checking/ Pays Interest: " + results);

        //click on yes
        Static_Methods_Logger.clickMethodByIndex(driver, "//*[@title='Deposit Rates']", 2, "deposit rates link", logger );

        //capture deposit rates page title
        System.out.println("The title is: " + driver.getTitle());
        logger.log(com.relevantcodes.extentreports.LogStatus.INFO, "The title is: " + driver.getTitle());

    }//end of depositRatesPage test

    @Test(priority = 3)
    public void forgotPasswordError() throws InterruptedException {

        //navigate to northfield bank homepage
        driver.navigate().to("https://www.enorthfield.com");

        //click on login
        Static_Methods_Logger.clickMethod(driver, "//*[@class='dropdownMenu']", "login", logger);//click login dropdown
        Thread.sleep(2000);

        //click forgot password
        Static_Methods_Logger.clickMethod(driver, "//*[text()='Forgot Password ']", "forgot password", logger);

        // switch to new tab
        swTabIn(driver, 1);

        Thread.sleep(4000);

        //type invalid username in Login ID field
        driver.findElement(By.xpath("//*[@id='fldUsername']")).sendKeys("gygjgyb");

        //click submit button
        Static_Methods_Logger.clickMethod(driver, "//*[text()='Submit']", "submit button", logger);

        //capture error message
        String errorMessage = Static_Methods_Logger.getTextMethod(driver, "//*[@type='error']", "error message", logger);
        System.out.println("The error message is: " + errorMessage);
        logger.log(com.relevantcodes.extentreports.LogStatus.INFO, "The error message is: " + errorMessage);

    }//end of forgotPasswordError test

}//end of class
