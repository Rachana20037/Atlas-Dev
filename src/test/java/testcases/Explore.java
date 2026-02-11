package testcases;

import base.BaseTest;
import org.testng.annotations.Test;

import pageObject.ExplorePage;
import pageObject.FaqPage;
import utilities.ReadXLSdata;
import utilities.ScreenshotUtils;

public class Explore extends BaseTest {

  @Test(dataProvider = "login_testdata", dataProviderClass = ReadXLSdata.class)
    public void NavbarClick(String username, String password) throws InterruptedException {
	  
	  // ✅ Login once using helper
      login(username, password);
      Thread.sleep(2000);

        ExplorePage explorePage= new ExplorePage(driver);
        Thread.sleep(3000);
        
        explorePage.popUpSkipClick();
        Thread.sleep(3000);
        FaqPage faqPage = new FaqPage(driver);
		faqPage.faqsClick();
		
		faqPage.faqs_questionClick();
		System.out.println("hogya khatam ");
        
        /* explorePage.exploreClick();
        Thread.sleep(3000);
        
        explorePage.usecasesClick();
        Thread.sleep(3000);
        
        explorePage.AllUsecaseClick();
        Thread.sleep(3000);
        
        explorePage.pageArrow();
        Thread.sleep(3000);
        
        explorePage.viewUsecasesClick();
        Thread.sleep(3000);
        */
    }
}
