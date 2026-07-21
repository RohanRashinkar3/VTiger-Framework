package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws Exception {
		
		FileInputStream fis = new FileInputStream("C:\\Users\\MOMO\\Desktop\\Selenium 8_30\\TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Flowers");
		Row r;
		Cell c;
		try {
			r=sh.getRow(6);
		}catch(Exception e) {
			sh=wb.createSheet("Flowers");
			r=sh.createRow(6);
		}
		try {
			c=r.getCell(2);
		}catch(Exception e) {
			r=sh.createRow(6);
			c=r.createCell(2);
		}
		try {
			c.setCellValue("Flower2");
		}catch(Exception e) {
			c=r.createCell(2);
			c.setCellValue("Flower2");
		}
		
//		Row r = sh.getRow(1);
//		Cell c = r.getCell(1);
//		String value = c.getStringCellValue();
//		double value = c.getNumericCellValue();
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\MOMO\\Desktop\\Selenium 8_30\\TestData.xlsx");
		wb.write(fos);
//		System.out.println(value);
		
	}
}
