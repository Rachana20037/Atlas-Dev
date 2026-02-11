package utilities;

public class ExcelUtiliesDemo {
	
	public static void main(String[] args) {
		String projPath = System.getProperty("user.dir");
		ExcelUtilies excel = new ExcelUtilies(projPath + "/src/test/resources/testdata/LoginData.xlsx", "DemoTest");
		excel.getRowCount();
		excel.getCellDataString(0, 0);
		excel.getCellDataNumber(1, 1);
		
	}

}
