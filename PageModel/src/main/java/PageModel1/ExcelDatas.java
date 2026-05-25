package PageModel1;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDatas {
	
	public static Object[][] data1() throws IOException{
	
	String path="./Data/Datas.xlsx";
	FileInputStream fil=new FileInputStream(path);
	XSSFWorkbook wbook= new XSSFWorkbook(fil);
	XSSFSheet sheet= wbook.getSheetAt(0);
	int row=sheet.getLastRowNum();
	int col=sheet.getRow(0).getLastCellNum();
	Object[][] data=new Object[row][col];
	XSSFRow ro;
	for (int i = 1; i <=row; i++) {
		ro = sheet.getRow(i);
		
		for (int j = 0; j < col; j++) {
			data[i-1][j]= ro.getCell(j).toString();
		}
	}
	wbook.close();
	return data;
	
	
	
	}
	//test
}
