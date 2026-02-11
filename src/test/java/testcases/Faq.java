
package testcases;

import base.BaseTest;
import org.testng.annotations.Test;

import pageObject.ExplorePage;
import pageObject.FaqPage;
import pageObject.HomePage;
import utilities.ReadXLSdata;
import utilities.ScreenshotUtils;

public class Faq extends BaseTest {

	@Test(dataProvider = "login_testdata", dataProviderClass = ReadXLSdata.class)
	public void NavbarClick(String username, String password) throws InterruptedException {

		// ✅ Login once using helper
		login(username, password);
		ExplorePage explorePage = new ExplorePage(driver);
		explorePage.popUpSkipClick();
		Thread.sleep(3000); 
		System.out.println("Click nhi hua ");
		// Navigate to FAQs
		FaqPage faqPage = new FaqPage(driver);
		faqPage.faqsClick();
		faqPage.faqs_questionClick();
		System.out.println("hogya khatam ");

	}
}
