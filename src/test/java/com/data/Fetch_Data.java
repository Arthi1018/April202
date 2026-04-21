package com.data;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Fetch_Data {
	
	public static void main(String[] args) throws IOException {
		
		File f=new File("C:\\Users\\Arthiha\\Desktop\\Data fetch.xlsx");
		
		FileInputStream fis=new FileInputStream(f);
		
		Workbook wb=new XSSFWorkbook(fis);
		
		Sheet s = wb.getSheetAt(1);
		
		Row r = s.getRow(0);
		
		Cell c = r.getCell(1);
		
		CellType type = c.getCellType();
		
		if (type.equals(CellType.STRING)) {
			String value = c.getStringCellValue();
			System.out.println(value);
		}else {
			double d = c.getNumericCellValue();
			System.out.println(d);
		}
		
		
		
	}

}
