/*package testcases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import base.BaseTest;
import pageObject.DashboardPage;
import pageObject.ExplorePage;
import pageObject.FaqPage;
import pageObject.HomePage;
import utilities.ReadXLSdata;

public class Dashboard extends BaseTest{
	@Test(dataProvider = "login_testdata", dataProviderClass = ReadXLSdata.class)
	public void NavbarClick(String username, String password) throws InterruptedException {

		// ✅ Login once using helper
		login(username, password);
		Thread.sleep(50000);
		
		
		ExplorePage explorePage = new ExplorePage(driver);
		explorePage.popUpSkipClick();
		Thread.sleep(3000); 
		
		HomePage homePage = new HomePage(driver);
		homePage.dashboardClick();
	
		DashboardPage dashboardPage = new DashboardPage(driver);
		
		dashboardPage.wlcm_card();
		
		dashboardPage.env_card();
		dashboardPage.product_card();
		dashboardPage.API_Consumption_section();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");

		dashboardPage.API_Performance_section();

		dashboardPage.TopAPIsConsumedTab();
		
}
}
*/
package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pageObject.DashboardPage;
import pageObject.HomePage;
import utilities.ReadXLSdata;

public class Dashboard extends BaseTest {

    @Test(dataProvider = "login_testdata", dataProviderClass = ReadXLSdata.class)
    public void verify_dashboard_widgets_and_tabs(String username, String password) {

        // Login
        login(username, password);

        // Navigate
        HomePage homePage = new HomePage(driver);
        homePage.skipPopupIfPresent();

        DashboardPage dashboardPage = homePage.goToDashboard();

        // Assertions (this is the test)
        Assert.assertTrue(dashboardPage.isWelcomeMessageDisplayed(),
                "Welcome message not visible");

        Assert.assertTrue(dashboardPage.isEnvironmentSummaryVisible(),
                "Environment Summary card missing");

        Assert.assertTrue(dashboardPage.isProductSummaryVisible(),
                "Product Summary card missing");

        Assert.assertTrue(dashboardPage.isApiConsumptionSectionVisible(),
                "API Consumption section missing");

        Assert.assertTrue(dashboardPage.isApiPerformanceSectionVisible(),
                "API Performance section missing");

        // Tab switch verification
        dashboardPage.switchToTopApisConsumed();
        Assert.assertTrue(dashboardPage.isApiConsumptionSectionVisible(),
                "Top APIs Consumed tab did not load");
    }
}


