
package testcases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import base.BaseTest;
import pageObject.DashboardPage;
import pageObject.ExplorePage;
import pageObject.FaqPage;
import pageObject.HomePage;
import utilities.ReadXLSdata;

public class Dashbaord_TC2 extends BaseTest{
	@Test(dataProvider = "login_testdata", dataProviderClass = ReadXLSdata.class)
	public void NavbarClick(String username, String password) throws InterruptedException {

		// ✅ Login once using helper
		login(username, password);
//		Thread.sleep(50000);
		
		
		ExplorePage explorePage = new ExplorePage(driver);
		explorePage.popUpSkipClick();
		Thread.sleep(3000); 
		
		HomePage homePage = new HomePage(driver);
		homePage.dashboardClick();
	
		DashboardPage dashboardPage = new DashboardPage(driver);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");

		dashboardPage.TopAPIsConsumedTab();
//		dashboardPage.wlcm_card();
//		
//		dashboardPage.env_card();
//		dashboardPage.product_card();
//		dashboardPage.API_Consumption_section();
//		dashboardPage.API_Performance_section();
		
		
		
}
}

