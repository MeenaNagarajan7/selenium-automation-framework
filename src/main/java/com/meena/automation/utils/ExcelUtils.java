package com.meena.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.meena.automation.pages.LoginPage;

public class ExcelUtils {

	List<String> emailID=new ArrayList<String>();
	List<String> passwordvalue=new ArrayList<String>();
	List<String> testType=new ArrayList<String>();
	List<String> expectedResult=new ArrayList<String>();

	List<String> nameOnCard=new ArrayList<String>();
	List<String> cardNumber=new ArrayList<String>();
	List<String> CVV=new ArrayList<String>();
	List<String> expiryMonth=new ArrayList<String>();
	List<String> expiryYear=new ArrayList<String>();
	List<String> testCase=new ArrayList<String>();
	List<String> result=new ArrayList<String>();


	List<String> name=new ArrayList<String>();
	List<String> email=new ArrayList<String>();
	List<String> password=new ArrayList<String>();
	List<String> firstName=new ArrayList<String>();
	List<String> lastName=new ArrayList<String>();
	List<String> address=new ArrayList<String>();
	List<String> country=new ArrayList<String>();
	List<String> state=new ArrayList<String>();
	List<String> city=new ArrayList<String>();
	List<String> zipcode=new ArrayList<String>();
	List<String> mobile=new ArrayList<String>();




	public  void readExcel() throws IOException {
		FileInputStream excel=new FileInputStream("C:\\Users\\prade\\eclipse-workspace\\qa-automation-framework\\src\\main\\resources\\TestData.xlsx");
		Workbook workbook=new XSSFWorkbook(excel);
		Sheet sheet=workbook.getSheet("Login");
		Iterator<Row> rowIterator= sheet.iterator();
		//to skip header row
		if(rowIterator.hasNext()) {
			rowIterator.next();
		}
		while(rowIterator.hasNext()) {
			Row rowValue=rowIterator.next(); 
			Iterator<Cell> columnIterator=rowValue.iterator();
			int i=0;
			while(columnIterator.hasNext()) {
				Cell cellValue=columnIterator.next();
				if(i==0) {
					if(cellValue!=null) {
						emailID.add(cellValue.getStringCellValue());	
					}else {
						emailID.add("");
					}}
				else if(i==1) {
					if(cellValue!=null) {
						passwordvalue.add(cellValue.getStringCellValue());	
					}else {
						passwordvalue.add("");
					}}
				else if(i==2){
					testType.add(cellValue.getStringCellValue());
				}
				else if(i==3) {
					expectedResult.add(cellValue.getStringCellValue());
				}
				i++;
			}}

	}

	public  void readRegistrationData() throws IOException {
		FileInputStream excel=new FileInputStream("C:\\Users\\prade\\eclipse-workspace\\qa-automation-framework\\src\\main\\resources\\TestData.xlsx");
		Workbook workbook=new XSSFWorkbook(excel);
		Sheet sheet=workbook.getSheet("RegistrationData");
		Iterator<Row> rowIterator= sheet.iterator();
		//to skip header row
		if(rowIterator.hasNext()) {
			rowIterator.next();
		}
		while(rowIterator.hasNext()) {
			Row rowValue=rowIterator.next(); 
			DataFormatter formatter = new DataFormatter();

			for(int i = 0; i <=11; i++) {

				Cell cellValue = rowValue.getCell(i);

				String value = "";

				if(cellValue != null) {
					value = formatter.formatCellValue(cellValue);
				}

				if(i==0) {
					name.add(value);
				}
				else if(i==1) {
					email.add(value);
				}
				else if(i==2) {
					password.add(value);
				}
				else if(i==3) {
					firstName.add(value);
				}
				else if(i==4) {
					lastName.add(value);
				}
				else if(i==5) {
					address.add(value);
				}
				else if(i==6) {
					country.add(value);
				}
				else if(i==7) {
					state.add(value);
				}
				else if(i==8) {
					city.add(value);
				}
				else if(i==9) {
					zipcode.add(value);
				}
				else if(i==10) {
					mobile.add(value);
				}
			}
		}


	}

	public  void readPaymentDetails() throws IOException {
		FileInputStream excel=new FileInputStream("C:\\Users\\prade\\eclipse-workspace\\qa-automation-framework\\src\\main\\resources\\TestData.xlsx");
		Workbook workbook=new XSSFWorkbook(excel);
		Sheet sheet=workbook.getSheet("Payment");
		Iterator<Row> rowIterator= sheet.iterator();
		//to skip header row
		if(rowIterator.hasNext()) {
			rowIterator.next();
		}
		while(rowIterator.hasNext()) {
			Row rowValue=rowIterator.next(); 
			DataFormatter formatter = new DataFormatter();

			for(int i = 0; i <= 6; i++) {

				Cell cellValue = rowValue.getCell(i);

				String value = "";

				if(cellValue != null) {
					value = formatter.formatCellValue(cellValue);
				}

				if(i==0) {
					nameOnCard.add(value);
				}
				else if(i==1) {
					cardNumber.add(value);
				}
				else if(i==2) {
					CVV.add(value);
				}
				else if(i==3) {
					expiryMonth.add(value);
				}
				else if(i==4) {
					expiryYear.add(value);
				}
				else if(i==5) {
					testCase.add(value);
				}
				else if(i==6) {
					result.add(value);
				}
			}
		}


	}


	public  static void main(String[] args) throws IOException  {
		ExcelUtils excelUtils=new ExcelUtils();
		excelUtils.readExcel();
		excelUtils.readPaymentDetails();
		excelUtils.readRegistrationData();

	}



}
