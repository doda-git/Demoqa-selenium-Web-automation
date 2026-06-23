package com.demoqa.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {
	public static Object[][] getExcelData(String filePath, String sheetName) throws IOException {
		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook workBook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workBook.getSheet(sheetName);
		//System.out.println("Total rows detected: " + sheet.getPhysicalNumberOfRows());
		int rowCount = sheet.getPhysicalNumberOfRows();
		int colCount = sheet.getRow(0).getPhysicalNumberOfCells();
		Object[][] data = new Object[rowCount - 1][colCount];
		DataFormatter formatter = new DataFormatter();
		for (int i = 1; i < rowCount; i++) {
			for (int j = 0; j < colCount; j++){
				Cell cell = sheet.getRow(i).getCell(j,Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
				data[i - 1][j] = formatter.formatCellValue(cell);
			}
		}
		workBook.close();
		fis.close();
		return data;
	} 
}
