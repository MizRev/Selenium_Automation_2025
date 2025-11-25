package Reuseable_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Static_Methods {

    //method to click on any element
    public static void clickMethod(WebDriver driver, String xpath, String elementName){

        //define explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
        }catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
        }
    }//end of click method

    //method to click on any element by index
    public static void clickMethodByIndex(WebDriver driver, String xpath, int index, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
        }catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
        }
    }//end of click method by Index

    //method to send keys to any element
    public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).sendKeys(userValue);
        } catch (Exception e) {
            System.out.println("Unable to send keys on element " + elementName + " " + e);
        }
    }//end of send keys method

    // method to return a value from any element using getText
    public static String getTextMethod(WebDriver driver, String xpath, String elementName) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
        }//end of try catch
        return returnValue;
    }//end of get text method

    //method for Chrome Options with Webdriver.
    public static WebDriver ChrOpDr() {

          ChromeOptions options = new ChromeOptions();
          options.addArguments("start-maximized");
          options.addArguments("incognito");
         // options.addArguments("headless");
          WebDriver ChrOpDr = new ChromeDriver(options);

        return new ChromeDriver(options);
    }//end of ChrOpDr method

    //method for select by visible text with dropdown
    public static void selVisText(WebDriver driver, String xpath, String visibleText, String elementName) {
        //define explicit wait here
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));


            Select dDown = new Select(element);
            dDown.selectByVisibleText(visibleText);

        } catch (Exception e) {
            System.out.println("Unable to select by visible text on element " + elementName + " " + e);
        }//end of try catch
    }//end of select by visible text

    //method to switch to tab by index
    public static void swTabIn(WebDriver driver, int tab){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
         ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
         driver.switchTo().window(tabs.get(tab));
        } catch (Exception e) {
            System.out.println("Unable to switch to tab by index " + e);
        }//end of try catch
    }//end of switch to tab by index method

    //create a method to scroll by element
    public static void scrElmt(WebDriver driver, String xpath, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            //initialize JavascriptExecutor
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            jse.executeScript("arguments[0].scrollIntoView(true);",element);
        } catch (Exception e) {
            System.out.println("Unable to scroll by element " + elementName + " " + e);
        }//end of try catch
    }//end of scroll by element method


}//end of class





