package SeleniumPractice;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataFromExcel {
	
	public static void main(String[] args) throws IOException
	{
		String path = "D:\\AutomationFramework\\SeleniumPracticeProgram\\Excel_File\\Data.xlsx";
		
		FileInputStream fis = new FileInputStream(path);
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet = wb.getSheet("Sheet1");
		
				
		int rowcount = sheet.getLastRowNum();
		System.out.println("Total Row Count : " + rowcount);
		
		int colcount = sheet.getRow(0).getLastCellNum();
		System.out.println("Total Column : " + colcount);
		
		// print excel data
		
		for(int i= 0; i<=rowcount; i++)
		{
			XSSFRow row = sheet.getRow(i);
			
			for(int j=0; j<colcount; j ++)
			{
				XSSFCell cell = row.getCell(j);
				
				System.out.print(cell.toString() + "\t");
			}
			System.out.println();
		}
		wb.close();
		fis.close();
	}
}