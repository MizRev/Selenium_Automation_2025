package Reuseable_Methods;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

import static Reuseable_Methods.Static_Methods_Logger.ChrOpDr;

public class Annotation_Methods {
    public static WebDriver driver; //global driver variable
    public static ExtentReports reports; //this will create a repot file
    public static ExtentTest logger; //this will define a test step and generate logs

    @BeforeSuite
    public void setUpSuite(){
        driver = ChrOpDr();
        //define the report path here
        reports = new ExtentReports("src/html_report/Automation_Report.html",true);
    }//end of before suite

    @AfterSuite
    public void quitSuite(){
        driver.quit();
        //we need to end the logger/status for all tests
        reports.endTest(logger);
        //write everything to the report
        reports.flush();
    }//end of after suite

    @BeforeMethod
    public void captureTestName(Method methodName){
        //this will capture the name of each @Test method that will run
  //      String testName = Thread.currentThread().getStackTrace()[2].getMethodName();
        logger = reports.startTest(methodName.getName());//this is giving a name to a test for your report
    }//end of before method
}//end of class
