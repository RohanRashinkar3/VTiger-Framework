package practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import genaricUtility.ExcelUtility;

public class WritingDataToPropertiesFile02 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		ExcelUtility eutil = new ExcelUtility();
		eutil.writeDataToExcel("Leads", 0, 4, "Test");
	}
}
