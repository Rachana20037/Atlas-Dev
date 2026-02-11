package utilities;

import java.io.IOException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilies {
	static String projPath;
	static XSSFWorkbook workbook;
	static XSSFSheet sheet;
	
	public ExcelUtilies(String excelPath , String sheetName) {
		
		try {
//			projPath = System.getProperty("user.dir");
			workbook = new XSSFWorkbook(excelPath);
			sheet = workbook.getSheet(sheetName);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
	}

	public static void main(String[] args) {
		getRowCount();
		getCellDataString(0,0);
		getCellDataNumber(1,1);
	}

	public static int getRowCount() {
		int rowCount=0;
		try {	
			rowCount = sheet.getPhysicalNumberOfRows();
			System.out.println("NO. of rows: " + rowCount);
		} catch (Exception e) {
			System.out.println(e.getStackTrace());
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
		}
		return  rowCount;

	}
	public static int getColCount() {
		int ColCount =0;
		try {
			ColCount = sheet.getRow(0).getLastCellNum();
			System.out.println("NO. of col: " + ColCount);
		} catch (Exception e) {
			System.out.println(e.getStackTrace());
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
		}
		return ColCount;
	}
	
	public static String getCellDataString(int rowNum,int colNum) {
		String cellData= null;
		try {
		
			cellData = sheet.getRow(rowNum).getCell(colNum).getStringCellValue();
			System.out.println("Cell Data 	: " + cellData);
		} catch (Exception e) {
			System.out.println(e.getStackTrace());
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
		}
		return cellData;
	}
	
	public static void getCellDataNumber(int rowNum,int colNum) {

		try {
			
			double cellData = sheet.getRow(rowNum).getCell(colNum).getNumericCellValue();
			System.out.println("Cell Data 	: " + cellData);
		} catch (Exception e) {
			System.out.println(e.getStackTrace());
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
		}

	}

}
