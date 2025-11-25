package ActionItem;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.util.ArrayList;

import static Reuseable_Methods.Static_Methods.*;
import static java.sql.DriverManager.getDriver;

public class TestNG_Reuseable {
    //declare the global variables outside the methods so that it can be reusable with other annotation methods
    WebDriver driver;
    //declare the arraylist variable
    ArrayList<String> policyTypes = new ArrayList<>();
    ArrayList<String> Cities = new ArrayList<>();

    @BeforeSuite
    //call method to set up driver from static methods class
    public void setUpDriver() {
        driver = ChrOpDr();
    }//end of before suite

    @AfterSuite
    public void quitDriver() {
        driver.quit();
    }//end of after suite


    @Test(priority = 1)

    public void TC1_GeicoLoginTest() {

        //add values to array list
        policyTypes.add("Snowmobile");
        policyTypes.add("Motorcycle");
        policyTypes.add("Homeowners");

        //create a for loop to select policy types to log in

        for (int i = 0; i < policyTypes.size(); i++) {

            driver.navigate().to("https://www.geico.com");

            // click on login button
            clickMethod(driver, "//*[text()='Log In']", "loginButton");

            //select the policy type from login dropdown by visible text
            selVisText(driver, "//*[@id='manage_select']", policyTypes.get(i), "policyTypeDropdown");

            //click on login button
            clickMethod(driver, "//*[@id='manageSubmit']", "loginButton");

            System.out.println("Successfully attempted to login with policy type: " + policyTypes.get(i));

        }//end of for loop
    }//end of test1

    @Test(priority = 2)

    public void NorthfieldBankSwitchTabs() throws InterruptedException {

        //navigate to northfield bank homepage
        driver.navigate().to("https://www.enorthfield.com");

        //click on login
        clickMethod(driver, "//*[@class='dropdownMenu']", "login");//click login dropdown
        Thread.sleep(2000);

        //click forgot password
        clickMethod(driver, "//*[text()='Forgot Password ']", "forgot password");

        // switch to new tab
        swTabIn(driver, 1);

        //print the title of the new tab
        System.out.println("The title of the new tab is: " + driver.getTitle());

    }//end of test2


}//end of class


