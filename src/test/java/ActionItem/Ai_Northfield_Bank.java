package ActionItem;

import Reuseable_Methods.Annotation_Methods;
import Reuseable_Methods.Static_Methods_Logger;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.util.ArrayList;

import static Reuseable_Methods.Static_Methods.*;
import static java.lang.reflect.Array.get;

public class Ai_Northfield_Bank extends Annotation_Methods {

    ArrayList<String> zipCodes = new ArrayList<>();

    @Test(priority = 1)
    public void findABranchTest() throws InterruptedException {

        //add values to array list
        zipCodes.add("10305");
        zipCodes.add("10308");
        zipCodes.add("10312");

        for (int i = 0; i < zipCodes.size(); i++) {

            //navigate to northfield bank homepage
            driver.navigate().to("https://www.enorthfield.com");

            Thread.sleep(2000);

            //click find a branch at top of the page
            Static_Methods_Logger.clickMethod(driver,"//*[text()='Find a Branch']", "Find A Branch", logger );

            Thread.sleep(3000);

            //scroll into view branch locations
            Static_Methods_Logger.scrElmt(driver, "//*[text()='Home']", "Scroll to Home", logger);

            Thread.sleep(3000);

            //enter zipCode fron arraylist on search field
            Static_Methods_Logger.sendKeysMethod(driver,"//*[@id='txtZipCode']",zipCodes.get(i), "Zip Code Field", logger );


            //click on search button
            Static_Methods_Logger.clickMethod(driver,"//*[@id='btnSearch']", "Search Button", logger );

            //print the first branch result
            String result = Static_Methods_Logger.getTextMethod(driver,"//*[@class='addresssec']", "Branch Result", logger );
            System.out.println("Branch result is: " + result);
            logger.log(com.relevantcodes.extentreports.LogStatus.INFO, "Branch result is: " + result);

            //click on first branch result
            Static_Methods_Logger.clickMethod(driver, "(//*[text()='Branch Details'])[1]", "Branch Details", logger);

            Thread.sleep(3000);

            //scroll down to get directions
            Static_Methods_Logger.scrElmt(driver, "//*[text()='Get Directions']", "Scroll to Get Directions", logger);

            //capture branch manager name and print
            String managerName = driver.findElements(By.xpath("//*[@class='contentwrap']")).get(1).getText();
            System.out.println(" " + managerName);
            logger.log(com.relevantcodes.extentreports.LogStatus.INFO, "Branch Manager Name is: " + managerName);

        }//end of for loop

    }//end of test

    @Test(dependsOnMethods = "findABranchTest")
    public void getBranchManagerName () throws InterruptedException {


    }//end of get branch manager name test


    @Test(priority = 2)
    public void getDirections () throws InterruptedException {

        //navigate to northfield bank homepage
        driver.navigate().to("https://www.enorthfield.com");

        Thread.sleep(3000);

        //click find a branch at top of the page
        Static_Methods_Logger.clickMethod(driver,"//*[text()='Find a Branch']", "Find A Branch", logger );

        //click on get directions
        Static_Methods_Logger.clickMethod(driver, "//*[text()='Get Directions']", "Get Directions", logger);

        //clock proceed on Google third party navigation pop up
        Static_Methods_Logger.clickMethod(driver, "//*[text()='Proceed']", "Proceed Button", logger);

        //switch to new tab
        Static_Methods_Logger.swTabIn(driver, 1, logger);

        Thread.sleep(3000);

        //print the title of the new tab
        System.out.println("The title of the new tab is: " + driver.getTitle());
        logger.log(com.relevantcodes.extentreports.LogStatus.INFO, "The title of the new tab is: " + driver.getTitle());

    }//end of get directions test



}//end of class
