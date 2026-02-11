package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExcelDataProvider {

//	  public  void main(String[] args) {
//		String excelPath="C:\\Users\\RachanaJaiswar\\eclipse-workspace\\Atlas_Dev\\src\\test\\resources\\testdata\\LoginData.xlsx";
//		testData(excelPath,"Sheet1");
//	}
	WebDriver driver = null;

	@BeforeTest
	public void setUpTest() {
		WebDriverManager.chromedriver().setup();
////		String projectPath = System.getProperty("user.dir");
////		System.setProperty("webdriver.chrome.driver", projectPath
//				+ "String excelPath=\"C:/Users/RachanaJaiswar/eclipse-workspace/Atlas_Dev/src/test/resources/testdata/LoginData.xlsx\";");
		driver = new ChromeDriver();
	}

	@Test(dataProvider = "test1data")
	public void test1(String username, String password) throws InterruptedException {
		System.out.println(username + " " + password);
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		Thread.sleep(5000);
	    driver.findElement(By.id("txtUsername")).sendKeys(username);
	    driver.findElement(By.id("txtPassword")).sendKeys(password);
	    Thread.sleep(2000);
	}

	@DataProvider(name = "test1data")
	public Object[][] getData() {
		String excelPath = "C:\\Users\\RachanaJaiswar\\eclipse-workspace\\Atlas_Dev\\src\\test\\resources\\testdata\\LoginData.xlsx";
		Object data[][] = testData(excelPath, "DemoTest");
		return data;
	}

	public Object[][] testData(String excelPath, String sheetName) {
		ExcelUtilies excel = new ExcelUtilies(excelPath, sheetName);
		int rowCount = excel.getRowCount();
		int colCount = excel.getColCount();

		Object data[][] = new Object[rowCount - 1][colCount];

		for (int i = 1; i < rowCount; i++) {
			for (int j = 0; j < colCount; j++) {
				String cellData = excel.getCellDataString(i, j);
				System.out.print(cellData + " | ");
				data[i - 1][j] = cellData;
			}
			System.out.println();
		}
		return data;
	}
}
