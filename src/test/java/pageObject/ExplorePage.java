
package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ExplorePage {
	WebDriver driver; // Instance created

	public ExplorePage(WebDriver driver) { // Constructor
		this.driver = driver;
		PageFactory.initElements(driver, this); // Initializes WebElements
	}
	
	@FindBy(xpath = "//button[.='Skip']")
	WebElement pop_upSkip;

	@FindBy(xpath = "//a[.='Explore APIs']")
	WebElement explore_nav;
	
	@FindBy(xpath = "(//button[.='Mutual Fund'])[2]")
	WebElement usecases;
	
	@FindBy(xpath = "//button[.='All Use Cases']")
	WebElement Allusecases;
	
	@FindBy(xpath = "(//body//div//div[@role='tabpanel']//div//div//div//div//button[2]") // Error here ❌❌❌❌
	WebElement pageArrow;
	
	@FindBy(xpath = "//h2[.='Finance Manager Agent']")
	WebElement ViewUsecases;
	
//	@FindBy(xpath = "(//span[.='View Usecase'])[1]")
//	WebElement viewUsecases;
	
	public void popUpSkipClick() {
		pop_upSkip.click();
	}
	
	public void exploreClick() {
		explore_nav.click();
	}
	
	public void usecasesClick() {
		usecases.click();
	}
	public void AllUsecaseClick() {
		Allusecases.click();
	}
	public void pageArrow() {
		pageArrow.click();
	}
	
	public void viewUsecasesClick() {
		ViewUsecases.click();
	}
}
