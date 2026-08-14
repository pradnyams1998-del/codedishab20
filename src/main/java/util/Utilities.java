package util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Properties;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Utilities {

		public static String readProperty(String key) {
			File file =new File("src/test/resources/testdata.properties");
			Properties prop;
			String p =null;
			
			try {
				FileInputStream fileInputStram = new FileInputStream(file);
				prop =new Properties();
				prop.load(fileInputStram);
				p=prop.getProperty(key);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return p;
		}
		
		//Drop Down
		public static void selectValueFromDropDown(WebElement dropdownSelect, String textToBeSelected) {
			Select select =new Select(dropdownSelect);
			select.selectByVisibleText(textToBeSelected);
		}
		
		//get all options from DropDown
		public static List<String> getAllDropdownOptions(WebElement dropdownSelect){
			Select select =new Select(dropdownSelect);
			List<WebElement> allOptions = select.getOptions();
			ArrayList<String> allOpt = new ArrayList<String>();
			for(WebElement elm:allOptions ) {
				allOpt.add(elm.getText());
			}
			return allOpt;
		}
		
		
		//Creating method for retrieving user data from Excel
		public static LinkedHashMap<Integer, List<Object>> readExcel(String filePath, String sheetName){
			
			LinkedHashMap<Integer, List<Object>> userDetails = new LinkedHashMap<Integer, List<Object>>();
			File file = new File(filePath);
			FileInputStream fileInputStream = null;
			XSSFWorkbook xssfWorkbook = null;
			try {
				fileInputStream = new FileInputStream(file);
				xssfWorkbook = new XSSFWorkbook(fileInputStream);
				XSSFSheet xssfSheet = xssfWorkbook.getSheet(sheetName);
				int lastRowNum = xssfSheet.getLastRowNum();
				ArrayList<Object> dt;
				for(int i =1; i<=lastRowNum;i++) {
					XSSFRow xssfRow=xssfSheet.getRow(i);
					dt=new ArrayList<Object>();
					int lastCellNum = xssfRow.getLastCellNum();
					for(int j =0;j<lastCellNum;j++) {
						if(CellType.STRING==xssfRow.getCell(j).getCellType()) {
							dt.add(xssfRow.getCell(j).getStringCellValue());
						}
						if(CellType.NUMERIC==xssfRow.getCell(j).getCellType()) {
							dt.add(xssfRow.getCell(j).getNumericCellValue());
						}
						if(CellType.BOOLEAN==xssfRow.getCell(j).getCellType()) {
							dt.add(xssfRow.getCell(j).getBooleanCellValue());
						}
							
					}
					userDetails.put(i, dt);
				}
				xssfWorkbook.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return userDetails;
		}
	}


