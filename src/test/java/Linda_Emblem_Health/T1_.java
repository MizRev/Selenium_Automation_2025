package Linda_Emblem_Health;

import Reuseable_Methods.Annotation_Methods;
import Reuseable_Methods.Static_Methods_Logger;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class T1_ extends Annotation_Methods {


    @Test (priority = 1)
    public void findANetworkPlan() throws InterruptedException {

        //navigate to emblem health homepage
        driver.navigate().to("https://www.emblemhealth.com");

        Thread.sleep(3000);

        //click on find a doctor
        Static_Methods_Logger.clickMethodByIndex(driver,"//*[text()='Find a Doctor']", 3, "find a doctor", logger );

        //click on find care
        Static_Methods_Logger.clickMethodByIndex(driver, "//*[contains(text(),'Find Care')]", 3, "find care", logger );

        //switch to new tab
        Static_Methods_Logger.swTabIn(driver, 1, logger);

        Thread.sleep(3000);

        //click on search network by plan
        Static_Methods_Logger.clickMethod(driver, "//*[@class='btnLabel1']", "search network by plan", logger );

        Thread.sleep(5000);

    }//end of find a provider test

    @Test (dependsOnMethods = "findANetworkPlan")
    public void individualAndFamilyPlanSearch() throws InterruptedException {

        //click on individual and family plans
        Static_Methods_Logger.clickMethod(driver, "//*[text()='Individual & Family Plans']", "individual and family plans", logger );

        //select essentials plan
        Static_Methods_Logger.clickMethod(driver, "//*[text()='Select']", "select essentials plan", logger );

        //click on primary care physician
        Static_Methods_Logger.clickMethod(driver, "//*[@value='PCP']", "primary care physician", logger );

        Thread.sleep(7000);

        //click on next button
        Static_Methods_Logger.clickMethod(driver, "//*[text()='Next']", "next button", logger );

         Thread.sleep(4000);

        //enter zip code
        Static_Methods_Logger.sendKeysMethod(driver, "//*[@type='text']", "33065", "zip code", logger );

        Thread.sleep(10000);

        //click on next
        Static_Methods_Logger.clickMethod(driver, "//*[@type='button']", "next button", logger );

        //capture the provider search results message
        String results = Static_Methods_Logger.getTextMethod(driver, "//*[contains(text(),'criteria ')]", "provider search results", logger );
        System.out.println("Provider search results message: " + results);
        logger.log(com.relevantcodes.extentreports.LogStatus.INFO, "Provider search results message: " + results);


    }//end of individualAndFamilyPlanSearch test

}//end of class
