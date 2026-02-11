package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExtentsReportDemo {
    public static void main(String[] args) {
        
        WebDriver driver = null;
        
        // initialize the HtmlReporter
        ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter("reports/extent.html");
        
        // initialize ExtentReports and attach the HtmlReporter
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
        
        // creating tests
        ExtentTest test1 = extent.createTest("MyFirstTest");
        test1.pass("details");

        // WebDriverManager setup (no need for chromedriver.exe)
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        
        test1.log(Status.INFO, "Starting Test Case");
        driver.get("https://google.com");
        test1.pass("Navigated to google.com");

        driver.findElement(By.name("q")).sendKeys("Automation");
        test1.pass("Entered text in Searchbox");

        driver.findElement(By.name("btnK")).sendKeys(Keys.RETURN);
        test1.pass("Pressed keyboard enter key");

        driver.close();
        driver.quit();
        test1.pass("Closed the browser");
        test1.info("Completed");
        
        // write results to report
        extent.flush();
    }
}
