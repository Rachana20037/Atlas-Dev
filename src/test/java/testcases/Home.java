/*
package testcases;

import base.BaseTest;
import org.testng.annotations.Test;

import pageObject.HomePage;
import utilities.ReadXLSdata;
import utilities.ScreenshotUtils;

public class Home extends BaseTest {

  @Test(dataProvider = "login_testdata", dataProviderClass = ReadXLSdata.class)
    public void NavbarClick(String username, String password) throws InterruptedException {
	  
	  // ✅ Login once using helper
      login(username, password);
      Thread.sleep(2000);

        HomePage homePage = new HomePage(driver);
        Thread.sleep(3000);
        
//        homePage.popUpClick();//Next
//        Thread.sleep(3000);
        
        homePage.popUpSkipClick();
        Thread.sleep(3000);
        homePage.homeClick();
       
        homePage.exploreClick();

        homePage.dashboardClick();
        
        homePage.logsClick();
        Thread.sleep(3000);
        
        homePage.applicationClick();
        Thread.sleep(3000);
        
        homePage.faqsClick();
        Thread.sleep(3000);
        
        homePage.contactClick();
        Thread.sleep(3000);
        
        homePage.logoClick();
        Thread.sleep(3000);
        
        homePage.profileClick();
        Thread.sleep(3000);

        // ✅ Take screenshot after login attempt
        ScreenshotUtils.takeScreenshot(driver, "Navbar_AllClicked ");

        System.out.println("🧪 Test Completed for the Navbar clicked action: ");
    }
}
*/

package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pageObject.HomePage;
import utilities.ReadXLSdata;
import utilities.ScreenshotUtils;

public class Home extends BaseTest {

    @Test(dataProvider = "login_testdata", dataProviderClass = ReadXLSdata.class)
    public void verify_navbar_navigation(String username, String password) {

        login(username, password);

        HomePage homePage = new HomePage(driver);
        homePage.skipPopupIfPresent();

        homePage.goToExplore();
        Assert.assertTrue(driver.getTitle().contains("Explore"),
                "Explore page not opened");

        homePage.goToDashboard();
        Assert.assertTrue(driver.getTitle().contains("Dashboard"),
                "Dashboard page not opened");

        homePage.goToLogs();
        Assert.assertTrue(driver.getTitle().contains("Logs"),
                "Logs page not opened");

        homePage.goToFaqs();
        Assert.assertTrue(driver.getTitle().contains("FAQs"),
                "FAQs page not opened");

        ScreenshotUtils.takeScreenshot(driver, "Navbar_Verified");
    }
}

