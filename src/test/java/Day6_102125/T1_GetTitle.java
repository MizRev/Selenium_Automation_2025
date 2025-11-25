package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_GetTitle {
    public static void main(String[] args) {
        //initialize the webdriver
        WebDriver driver = new ChromeDriver();
        //navigate to google home page
        driver.navigate().to("https://www.google.com");
        //maximize the browser
        driver.manage().window().maximize();
        //capture the titile of the page
        String actualTitle = driver.getTitle();
        //verift the actual title against expected title
        if (actualTitle.equals("Google")) {
            System.out.println("Title matches as expected");
        } else {
            System.out.println("Title doesn't match. Actual title is: " + actualTitle);
        }

    }// end of main
}// end of class
