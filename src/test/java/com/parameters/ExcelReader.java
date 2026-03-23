package com.parameters;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	public String[] loginReader(String filename) throws IOException {
		String filepath="src\\test\\resource\\ExcelFile\\"+filename;
		String[] cred=new String[2];
		FileInputStream fis=new FileInputStream(filepath);
		XSSFWorkbook work=new XSSFWorkbook(fis);
		Sheet sheet=work.getSheetAt(0);
		cred[0]=sheet.getRow(1).getCell(0).getStringCellValue();
		cred[1]=sheet.getRow(1).getCell(1).getStringCellValue();
		return cred;
	}
	public String[] getCred(int sheetno,int rowno) throws IOException {
		FileInputStream fis=new FileInputStream("src\\test\\resource\\ExcelFile\\excelfile.xlsx");
		XSSFWorkbook work=new XSSFWorkbook(fis);
		Sheet sheet=work.getSheetAt(sheetno);
		Row row=sheet.getRow(rowno);
		Cell cell1=row.getCell(0);
		String[] data=new String[1];
		data[0]=cell1.getStringCellValue();
		work.close();
		return data;
	}
}
