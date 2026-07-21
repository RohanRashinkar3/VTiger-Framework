package practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import genaricUtility.ExcelUtility;

public class FetchingDataFromExcelFile02 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		ExcelUtility eutil = new ExcelUtility();
		String value = eutil.getDataFromExcel("Leads", 1, 1);
		System.out.println(value);
	}
}
