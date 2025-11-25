package Reuseable_Methods;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Static_Methods_Logger {

    //method to click on any element
    public static void clickMethod(WebDriver driver, String xpath, String elementName, ExtentTest status){

        //define explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
            status.log(LogStatus.PASS, "Successfully clicked on element " + elementName);
        }catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to click on element " + elementName + " " + e);
        }
    }//end of click method

    //method to click on any element by index
    public static void clickMethodByIndex(WebDriver driver, String xpath, int index, String elementName, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
            status.log(LogStatus.PASS, "Successfully clicked on element " + elementName);
        }catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to click on element " + elementName + " " + e);
        }
    }//end of click method by Index

    //method to send keys to any element
    public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName, ExtentTest status) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            element.clear();
            element.sendKeys(userValue);
            status.log(LogStatus.PASS, "Successfully sent keys on element " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to send keys on element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to send keys on element " + elementName + " " + e);
        }
    }//end of send keys method

    // method to return a value from any element using getText
    public static String getTextMethod(WebDriver driver, String xpath, String elementName, ExtentTest status) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
            status.log(LogStatus.PASS, "Successfully got text on element " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to get text on element " + elementName + " " + e);
        }//end of try catch
        return returnValue;
    }//end of get text method

    //method for Chrome Options with Webdriver.
    public static WebDriver ChrOpDr() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");
        // options.addArguments("headless");
        WebDriver ChrOpDr = new  ChromeDriver(options);

        return ChrOpDr;
    }//end of ChrOpDr method

    //method for select by visible text with dropdown
    public static void selVisText(WebDriver driver, String xpath, String visibleText, String elementName,ExtentTest status) {

        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            Select dDown = new Select(element);
            dDown.selectByVisibleText(visibleText);
            status.log(LogStatus.PASS, "Successfully selected by visible text on element " + elementName);

        } catch (Exception e) {
            System.out.println("Unable to select by visible text on element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to select by visible text on element " + elementName + " " + e);
        }//end of try catch
    }//end of select by visible text

    //method to switch to tab by index
    public static void swTabIn(WebDriver driver, int tab, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(tabs.get(tab));
            status.log(LogStatus.PASS, "Successfully switched to tab by index " + tab);
        } catch (Exception e) {
            System.out.println("Unable to switch to tab by index " + e);
            status.log(LogStatus.FAIL, "Unable to switch to tab by index " + e);
        }//end of try catch
    }//end of switch to tab by index method

    //create a method to scroll by element
    public static void scrElmt(WebDriver driver, String xpath, String elementName, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            //initialize JavascriptExecutor
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(By.xpath(xpath));
            jse.executeScript("arguments[0].scrollIntoView(true);",element);
            status.log(LogStatus.PASS, "Successfully scrolled by element " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to scroll by element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to scroll by element " + elementName + " " + e);
        }//end of try catch
    }//end of scroll by element method

    //method for select by index with dropdown
    public static void ddSelIndex(WebDriver driver, String xpath, int index, String elementName,ExtentTest status) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            Select dDown = new Select(element);
            dDown.selectByIndex(index);
            status.log(LogStatus.PASS, "Successfully selected by index on element " + elementName);

        } catch (Exception e) {
            System.out.println("Unable to select by index on element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to select by index on element " + elementName + " " + e);
        }//end of try catch
    }//end of select by visible text//method for select by visible text with dropdown

    //method for select dropdown by Value
    public static void ddSelValue(WebDriver driver, String xpath, String value, String elementName,ExtentTest status) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {

            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            Select dDown = new Select(element);
            dDown.selectByValue(value);
            status.log(LogStatus.PASS, "Successfully selected by value on element " + elementName);

        } catch (Exception e) {
            System.out.println("Unable to select by value on element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to select by value on element " + elementName + " " + e);
        }//end of try catch
    }//end of select by visible text

    //method to click element from a list by index with custom timeout
    public static void clickElementFromList(WebDriver driver, By locator, int index, int timeout, ExtentTest status) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

            List<WebElement> elements = wait.until(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(locator)
            );

            if (index < 0 || index >= elements.size()) {
                throw new IllegalArgumentException("Invalid index: " + index +
                        " | Elements found: " + elements.size());
            }//end of if condition

            wait.until(ExpectedConditions.elementToBeClickable(elements.get(index))).click();
            status.log(LogStatus.PASS, "Successfully clicked element at index " + index + " for: " + locator);

        } catch (Exception e) {
            System.out.println("Failed to click element at index " + index + " for: " + locator);
            e.printStackTrace();
            status.log(LogStatus.FAIL, "Failed to click element at index " + index + " for: " + locator + " | Exception: " + e);
        }//end of try catch
    }//end of click element from list by index method

    //method to send keys to an element from a list by index
    public static void sendKeysToElementFromList(WebDriver driver, By locator, int index, String userValue, int timeout, ExtentTest status) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

            List<WebElement> elements = wait.until(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(locator)
            );

            if (index < 0 || index >= elements.size()) {
                throw new IllegalArgumentException("Invalid index: " + index +
                        " | Elements found: " + elements.size());
            }//end of if condition

            WebElement element = wait.until(ExpectedConditions.visibilityOf(elements.get(index)));
            element.clear();
            element.sendKeys(userValue);
            status.log(LogStatus.PASS, "Successfully sent keys to element at index " + index + " for: " + locator);

        } catch (Exception e) {
            System.out.println("Failed to send keys to element at index " + index + " for: " + locator);
            e.printStackTrace();
            status.log(LogStatus.FAIL, "Failed to send keys to element at index " + index + " for: " + locator + " | Exception: " + e);
        }//end of try catch
    }//end of send keys to element from list by index method


}//end of class


