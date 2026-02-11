
package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FaqPage {
	WebDriver driver; // Instance created

	public FaqPage(WebDriver driver) { // Constructor
		this.driver = driver;
		PageFactory.initElements(driver, this); // Initializes WebElements
	}
	
	@FindBy(xpath = "//a[.='FAQs']")
	WebElement faqs_nav;

	
	@FindBy(xpath = "//button[.='Who can use this portal? ']")
	WebElement faqs_question_open;

	
	public void faqsClick() {
		faqs_nav.click();
	}
	public void faqs_questionClick() {
		faqs_question_open.click();
	}
}
