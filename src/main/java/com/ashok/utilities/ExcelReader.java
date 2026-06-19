package com.ashok.utilities;

	import java.io.FileInputStream;

	import org.apache.poi.xssf.usermodel.XSSFSheet;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class ExcelReader {

	    public static void main(String[] args) throws Exception {

	        FileInputStream file =
	                new FileInputStream("src/test/resources/TestData.xlsx");

	        XSSFWorkbook workbook = new XSSFWorkbook(file);

	        XSSFSheet sheet =
	                workbook.getSheet("LoginData");

	        String username =
	                sheet.getRow(1).getCell(0).getStringCellValue();

	        String password =
	                sheet.getRow(1).getCell(1).getStringCellValue();

	        System.out.println(username);
	        System.out.println(password);
	        
	        int rows = sheet.getLastRowNum();

	        System.out.println("Total Rows = " + rows);

	        for(int i=1; i<=rows; i++) {

//	            String username =
//	                    sheet.getRow(i).getCell(0).getStringCellValue();
//
//	            String password =
//	                    sheet.getRow(i).getCell(1).getStringCellValue();

	            System.out.println(username + " | " + password);
	        }

	        workbook.close();
	        file.close();
	    }
	}
