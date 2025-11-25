package ActionItem;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class Automation_AI03 {
    public static void main(String[] args) throws InterruptedException {

                // Create an ArrayList for Hematology, Oncology, and Psychiatry
                ArrayList<String> DoctorsArrayList = new ArrayList<>();
                DoctorsArrayList.add("Hematology");
                DoctorsArrayList.add("Oncology");
                DoctorsArrayList.add("Psychiatry");

                // Initialize the ChromeOptions object
                ChromeOptions options = new ChromeOptions();
                options.addArguments("start-maximized");
                options.addArguments("incognito");

                // Define the WebDriver with chrome options
                WebDriver driver1 = new ChromeDriver(options);

                // Loop through each specialty in the ArrayList
                for (int i = 0; i < DoctorsArrayList.size(); i++) {

                    // Navigate to WebMD home page
                    driver1.navigate().to("https://www.webmd.com");

                    // Capture and verify title
                    String actualTitle = driver1.getTitle();
                    if (actualTitle.equals("WebMD - Better information. Better health.")) {
                        System.out.println("Title matches as expected");
                    } else {
                        System.out.println("Title doesn't match. Actual title is: " + actualTitle);
                    }

                    Thread.sleep(3000);
                    // Click on 'Find a Doctor'
                    driver1.findElement(By.xpath("//*[text()='Find a Doctor']")).click();

                    Thread.sleep(2000);
                    // Click on 'Find Providers by Specialty'
                    driver1.findElement(By.xpath("//*[text()='Find Providers by Specialty']")).click();

                    Thread.sleep(2000);
                    // Click on 'View All'
                    driver1.findElement(By.xpath("//*[text()=' View All ']")).click();

                    Thread.sleep(2000);
                    // enter specialty from ArrayList in search field
                    driver1.findElement(By.xpath("//*[@name='searchterm']")).sendKeys(DoctorsArrayList.get(i));

                    Thread.sleep(2000);

                    // Click on search icon
                    driver1.findElement(By.xpath("//*[@type='submit']")).submit();

                    Thread.sleep(7000);

                    // Capture search results
                    String results = driver1.findElement(By.xpath("//*[@class='count-txt']")).getText();

                    // Print only the search number from the results
                    String[] arrayMessage = results.split(" ");
                    System.out.println("My search number for " + DoctorsArrayList.get(i) + " is " + arrayMessage[0]);

                }// end of loop

                // Quit the session
                driver1.quit();

    }// end of main
}// end of class
