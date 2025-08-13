package packagename.ProjectName;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.openqa.selenium.edge.EdgeDriver;

public class Fetching_Excelsheet_Maven {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		

		FileInputStream fs = new FileInputStream("C:\\Users\\Dell\\eclipse-workspace\\Roshan_SeleniumProject\\excelsheet\\Excel_Roshan.xlsx");
		
		Workbook wb= WorkbookFactory.create(fs);
		String un=	NumberToTextConverter.toText(wb.getSheet("Login").getRow(2).getCell(0).getNumericCellValue());
		System.out.println(un);

	}

}
