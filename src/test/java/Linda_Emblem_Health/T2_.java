package Linda_Emblem_Health;

import Reuseable_Methods.Annotation_Methods;
import Reuseable_Methods.Static_Methods_Logger;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.annotations.Test;

public class T2_ extends Annotation_Methods {

    @Test (priority = 1)
    public void browseEssentialsPlan() throws InterruptedException {

        //navigate to emblem health homepage
        driver.navigate().to("https://www.emblemhealth.com");

        Thread.sleep(3000);

        //click on our plans
        Static_Methods_Logger.clickMethodByIndex(driver, "//*[text()='Our Plans']", 1, "our plans", logger );

        //click on individual and family
        Static_Methods_Logger.clickMethodByIndex(driver, "//*[contains(text(),'Individuals')]", 1, "individual and family", logger );

        //scroll by element to choose the right plan
        Static_Methods_Logger.scrElmt(driver, "//*[contains(text(),'Choose')]", "scroll to choose the right plan", logger );

        Thread.sleep(3000);

        //click 'View Plan' on Essentials plan
        Static_Methods_Logger.clickMethodByIndex(driver, "//*[contains(text(),'View Plans')]", 0, "view plans", logger);

        //capture Essential plan info banner text
        String infoBanner = Static_Methods_Logger.getTextMethod(driver,"//*[@class='summary']", "info banner", logger);
        System.out.println("" + infoBanner);
        logger.log(LogStatus.INFO,"The info banner says: " + infoBanner);

    }//end of test

    @Test (dependsOnMethods = "browseEssentialsPlan")
    public void dentalPlanNavigation() throws InterruptedException {

        Thread.sleep(3000);

        //scroll by element to helpful resources
        Static_Methods_Logger.scrElmt(driver, "//*[contains(text(),'Helpful')]", "Helpful Resources", logger);
        Thread.sleep(3000);

        //click on dental
        Static_Methods_Logger.clickMethodByIndex(driver,"//*[contains(@class,'generic-card has')]", 3, "dental",  logger);

        //scroll by element to new reason
        Static_Methods_Logger.scrElmt(driver, "//*[contains(text(),'Reason')]", "scroll to reason", logger);
        Thread.sleep(3000);

        //click on search now
        Static_Methods_Logger.clickMethod(driver,"//*[text()='Search Now']", "search now", logger );

        //switch to new tab
        Static_Methods_Logger.swTabIn(driver, 1, logger);

        Thread.sleep(5000);

        //capture title of the new tab
        System.out.println("The title of the new tab is: " + driver.getTitle());
        logger.log(com.relevantcodes.extentreports.LogStatus.INFO, "The title of the new tab is: " + driver.getTitle());

    }//end of dental plan test

    @Test (priority = 2)
    public void captureBlogTitle() throws InterruptedException {

        //navigate to emblem health homepage
        driver.navigate().to("https://www.emblemhealth.com");

        Thread.sleep(3000);

        //click on health and Live Well
        Static_Methods_Logger.clickMethodByIndex(driver,"//*[text()='Live Well']", 1, "live well", logger );

        //click on Health & Wellness Blog
        Static_Methods_Logger.clickMethodByIndex(driver, "//*[contains(text(),'Wellness Blog')]", 3, "health and wellness blog", logger );

        //click on the first Blog article
        Static_Methods_Logger.clickMethod(driver, "//*[@class='cmp-blog-card__item']", "first blog article", logger );

        //capture title of the blog article
        System.out.println("The title of the Blog is: " + driver.getTitle());
        logger.log(com.relevantcodes.extentreports.LogStatus.INFO, "The title of the Blog is: " + driver.getTitle());




    }//end of search provider test
}//end of class
