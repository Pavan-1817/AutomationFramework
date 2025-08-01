package data;

import org.testng.annotations.DataProvider;

import utils.ExcelRead;

public class DataProviders {
	
	
	@DataProvider(name = "orange")
	public Object[][] orangeHRM(){
		 ExcelRead reader = new ExcelRead();  
		 return reader.readExcel();
		    }
	}

