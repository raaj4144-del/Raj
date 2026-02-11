package demoshop.qa.utilities;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutility {

	static FileInputStream fis;
	static XSSFWorkbook book;
	static XSSFSheet sheet;
	static XSSFRow Row;
	static XSSFCell Cell;
	
	public static String getData(String excelpath, String sheetName,int row,int cell)
	fis = new FileInputStream(excelpath);
	book = new XSSFWorkbook(fis);
	sheet = book.getSheet(sheetName);
	Row = sheet.getRow(row);
	Cell = Row.getCell(cell);
	return Cell.getStringCellValue();
	
	
	public static String getData(String excelpath, String sheetName, int row, int cell)
	fis = new FileInputStream(excelpath);
	book = new XSSFWorkbook(fis);
	return book.getSheet(SheetName).getLastRowNum();
}
