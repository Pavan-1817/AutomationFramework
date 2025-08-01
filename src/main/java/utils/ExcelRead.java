package utils;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead {
	public static FileInputStream fis;
	public static XSSFWorkbook workbook;
	
	public Object[][] readExcel() {
		try {
			fis = new FileInputStream(new File(System.getProperty("user.dir")+"/src/main/resources/TestData.xlsx"));
			workbook = new XSSFWorkbook(fis);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		Sheet sheet = workbook.getSheet("Sheet1");
		String [][] data = new String[sheet.getLastRowNum()][sheet.getRow(0).getLastCellNum()];
		for(int i=1; i<=sheet.getLastRowNum();i++) {
			for(int j=0;j<sheet.getRow(i).getLastCellNum();j++) {
				String value = sheet.getRow(i).getCell(j).getStringCellValue();
				data[i-1][j] = value;
			}
			
		}
		return data;
	

	}
		
		
	}
