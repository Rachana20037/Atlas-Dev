/*
 * package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
	WebDriver driver;
	
	public DashboardPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//span[.='Welcome,']")
	WebElement wlcm_Text;
	
	@FindBy(xpath ="//span[.='Environment Summary']")
	WebElement env_card;
	
	@FindBy(xpath ="//span[.='Product Summary']")
	WebElement product_card;
	
	@FindBy(xpath ="//h1[.='API Consumption Insights']")
	WebElement API_Consumption_section;
	
	@FindBy(xpath ="//h1[.='API Performance Insights']")
	WebElement API_Performance_section;
	
	@FindBy(xpath ="//button[.='API Consumptions']")
	WebElement API_ConsumptionsTab;
	
	@FindBy(xpath ="//button[.='Top APIs Consumed']")
	WebElement Top_APIs_ConsumedTab;
	
	
	
	public void wlcm_card() {
		wlcm_Text.isDisplayed();		
	}
	
	public void env_card() {
		env_card.isDisplayed();
	}
	public void product_card() {
		product_card.isDisplayed();
	}
	public void API_Consumption_section() {
		API_Consumption_section.isDisplayed();
	}
	public void API_Performance_section() {
		API_Performance_section.isDisplayed();
	}
	public void TopAPIsConsumedTab() {
		Top_APIs_ConsumedTab.click();
	}
	
	
//	@FindBy(xpath = "//a[.='FAQs']")
//	WebElement faqs_nav;
}
*/

package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    /* ================= LOCATORS ================= */

    @FindBy(xpath = "//span[contains(text(),'Welcome')]")
    private WebElement welcomeText;

    @FindBy(xpath = "//span[.='Environment Summary']")
    private WebElement environmentCard;

    @FindBy(xpath = "//span[.='Product Summary']")
    private WebElement productCard;

    @FindBy(xpath = "//h1[.='API Consumption Insights']")
    private WebElement apiConsumptionSection;

    @FindBy(xpath = "//h1[.='API Performance Insights']")
    private WebElement apiPerformanceSection;

    @FindBy(xpath = "//button[.='API Consumptions']")
    private WebElement apiConsumptionsTab;

    @FindBy(xpath = "//button[.='Top APIs Consumed']")
    private WebElement topApisConsumedTab;

    /* ================= VALIDATIONS ================= */

    public boolean isWelcomeMessageDisplayed() {
        return isVisible(welcomeText);
    }

    public boolean isEnvironmentSummaryVisible() {
        return isVisible(environmentCard);
    }

    public boolean isProductSummaryVisible() {
        return isVisible(productCard);
    }

    public boolean isApiConsumptionSectionVisible() {
        return isVisible(apiConsumptionSection);
    }

    public boolean isApiPerformanceSectionVisible() {
        return isVisible(apiPerformanceSection);
    }

    /* ================= ACTIONS ================= */

    public void switchToTopApisConsumed() {
        click(topApisConsumedTab);
    }

    public void switchToApiConsumptions() {
        click(apiConsumptionsTab);
    }
}

