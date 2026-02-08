package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	
	public static String getParticluarRowData(int rowValue, int columnValue) {
		
		String data = null;
		
		try {
			File file=new File("C:\\Users\\Admin\\Downloads\\DataDriven_IPT.xlsx");
			Workbook book= new XSSFWorkbook(file);
			Sheet sheet=book.getSheet("Sheet2");
			Row row=sheet.getRow(rowValue);
			Cell cell=row.getCell(columnValue);
			
		//Below one will take only string values, to get numeric values we need to format the data
			//String data=cell.getStringCellValue();
			//System.out.println(data);
			
		//Formatting every cell to a String
			DataFormatter dataformat=new DataFormatter();
			data=dataformat.formatCellValue(cell);
			//System.out.println(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return data;
	}
	
	public static String getAllRowData(){
		try {
			File file = new File("C:\\\\Users\\\\Admin\\\\Downloads\\\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("Sheet1");
			
			int lastRowCount = sheet.getLastRowNum();
			System.out.println("No of Rows: "+lastRowCount);
			
			short lastCellCount = sheet.getRow(0).getLastCellNum();
			System.out.println("No of Columns: "+lastCellCount);
			
			for (int i = 1; i <= lastRowCount; i++) {
				Row row = sheet.getRow(i);
				for (int j = 0; j < lastCellCount; j++) {
					Cell cell = row.getCell(j);
					//Formatting
					DataFormatter dataFormat = new DataFormatter();
					String data = dataFormat.formatCellValue(cell);
					System.out.println(data);
				} 
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
		
	}
	
	public static void writeData() {
		try {
			File file = new File("C:\\\\Users\\\\Admin\\\\Downloads\\\\DataDriven_IPT.xlsx");
			FileInputStream fileInput= new FileInputStream(file);
			Workbook book = new XSSFWorkbook(fileInput);
			//Create new Sheet
			//book.createSheet("IPT_FEb_2026").createRow(0).createCell(0).setCellValue("Sandosh");
			
			//Adding Values to Sheet
			book.getSheet("IPT_FEb_2026").createRow(1).createCell(0).setCellValue("Arvind");
			FileOutputStream fileOutput=new FileOutputStream(file);
			book.write(fileOutput);
			System.out.println("---Successfully Updated---");
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		writeData();
		
	}
	
	
}
