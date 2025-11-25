package ActionItem;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;

public class Automation_Ai05_StateFarm {

    public static void main(String[] args) throws InterruptedException {

        //initialize WebDriver
        WebDriver driver = new ChromeDriver();

        //add incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("incognito");

        //call scrolling methods
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        //create Array Lists for multiple variables
        ArrayList<Integer> zipCode = new ArrayList<>();
        zipCode.add(11221);
        zipCode.add(11412);

        ArrayList<String> policyStart = new ArrayList<>();
        policyStart.add("11-04-2025");
        policyStart.add("11-05-2025");

        ArrayList<String> firstName = new ArrayList<>();
        firstName.add("John");
        firstName.add("Mary");

        ArrayList<Integer> roofInst = new ArrayList<>();
        roofInst.add(1990);
        roofInst.add(2005);

        ArrayList<String> lastName = new ArrayList<>();
        lastName.add("Doe");
        lastName.add("Smith");

        ArrayList<String> streetAdd = new ArrayList<>();
        streetAdd.add("17 Palmetto St");
        streetAdd.add("11560 Mexico St");

        ArrayList<String> dobs = new ArrayList<>();
        dobs.add("01/15/1985");
        dobs.add("02/20/1990");

        ArrayList<String> coFirstNames = new ArrayList<>();
        coFirstNames.add("Alice");
        coFirstNames.add("Bob");

        ArrayList<String> coLastNames = new ArrayList<>();
        coLastNames.add("Johnson");
        coLastNames.add("Williams");



        //loop through the ArrayLists to print values
        for (int i = 0; i < zipCode.size(); i++) {

            //navigate to State Farm homepage
            driver.navigate().to("https://www.statefarm.com");

            driver.manage().window().maximize();

            Thread.sleep(2500);

         try {
             //click on get a quote
             driver.findElement(By.xpath("//*[text()='Get a Quote']")).click();
         } catch (Exception e) {
             System.out.println("Unable to click on Get a Quote " + e);
            }//end of try catch


            Thread.sleep(2500);

         try {
             //select dropdown for Homeowners by value
             WebElement homeOwners = driver.findElement(By.xpath("//*[@name='productName']"));
             Select dropDown = new Select(homeOwners);
             dropDown.selectByValue("Homeowners");
         }catch (Exception e) {
                System.out.println("Unable to select Homeowners from dropdown " + e);
         }//end of try catch

            Thread.sleep(2000);

         try {
             //clear then enter zip code from ArrayList in search field
            WebElement zipCde = driver.findElement(By.xpath("//*[@name='zipCode']"));
            zipCde.clear();
            zipCde.sendKeys(String.valueOf(zipCode.get(i)));
         } catch (Exception e) {
                System.out.println("Unable to enter zip code " + e);
         }//end of try catch

            Thread.sleep(2000);

         try {
             //click start a quote
             driver.findElement(By.xpath("//*[@id='quote-submit-button1']")).click();
         } catch (Exception e) {
             System.out.println("Unable to click on Start a Quote " + e);
         }//end of try catch

            Thread.sleep(2000);

         try {
             //enter street address
             WebElement street = driver.findElement(By.xpath("//*[@id='insuredStreet1-id']"));
             street.sendKeys(policyStart.get(i));
         } catch (Exception e) {
                System.out.println("Unable to enter street address " + e);
            }//end of try catch

        try {
            //enter Policy start date from arrayList
            WebElement policyDate = driver.findElement(By.xpath("//*[@id='policyStartDate-id']"));
            policyDate.sendKeys(policyStart.get(i));
        } catch (Exception e) {
            System.out.println("Unable to enter policy start date " + e);
        }//end of try catch

         try {
             //press continue button
             driver.findElement(By.xpath("//*[@type='continue']")).click();
         } catch (Exception e) {
                System.out.println("Unable to click on Continue button " + e);
            }//end of try catch

            Thread.sleep(2000);

         try {
             //select dropdown for Brooklyn from fire protection area
                WebElement fireProtection = driver.findElement(By.xpath("//*[@class='-oneX-dropdown']"));
                Select dropDown1 = new Select(fireProtection);
                dropDown1.selectByIndex(1);
         }catch (Exception e) {
                System.out.println("Unable to select Brooklyn from dropdown " + e);
         }//end of try catch

         try {
             //press continue button
                driver.findElement(By.xpath("//*[@type='continue']")).click();
         } catch (Exception e) {
                System.out.println("Unable to click on Continue button " + e);
            }//end of try catch

            Thread.sleep(2000);

         try {
             //enter roof installation year from arrayList
             WebElement roofYear = driver.findElement(By.xpath("//*[@id='yearRoofInstalled-id']"));
             roofYear.sendKeys(String.valueOf(roofInst.get(i)));
         } catch (Exception  e) {
                System.out.println("Unable to enter roof installation year " + e);
            }//end of try catch

         try {
             //press continue button
                driver.findElement(By.xpath("//*[@type='continue']")).click();
         } catch (Exception e) {
                System.out.println("Unable to click on Continue button " + e);
            }//end of try catch

            Thread.sleep(2000);

         try {
             //print out info page 'what we found about your home'
                WebElement infoPage = driver.findElement(By.xpath("//*[contains(@class,'margins')]"));
             System.out.println(infoPage.getText());
         }catch (Exception e) {
                System.out.println("Unable to find info page about your home " + e);
         }//end of try catch

         try {
             //scroll by Web Element Roof Cover
                WebElement roofCover = driver.findElement(By.xpath("//*[text()='Roof Cover']"));
                jse.executeScript("arguments[0].scrollIntoView(true);",roofCover);
         }catch (Exception e) {
                System.out.println("Unable to scroll to Roof Cover section " + e);
         }//end of try catch

         try {
             //press continue button
                driver.findElement(By.xpath("//*[@type='continue']")).click();
         } catch (Exception e) {
                System.out.println("Unable to click on Continue button " + e);
            }//end of try catch

         try {
             //capture error message that State Farm is having technical difficulties
                WebElement message = driver.findElement(By.xpath("//*[contains(@class,'md-8')]"));
             if (message.isDisplayed()) {
                 System.out.println("Error message: " + message.getText());
             }
         } catch (Exception e) {
                System.out.println("Unable to find error message " + e);
            }//end of try catch

        }//end of loop

        //quit the driver
        driver.quit();


    }//end of main
}//end of class
