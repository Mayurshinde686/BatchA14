package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class EvenOdd 
{	
	@Test
	public void readExcel() throws InterruptedException, IOException
	{

		FileInputStream fls=new FileInputStream("D:\\Selenium\\Book1.xlsx"); 
		Workbook wb=WorkbookFactory.create(fls);
		Sheet sh = wb.getSheet("Sheet1");
		
		int row=sh.getPhysicalNumberOfRows();
		int colom=sh.getRow(0).getPhysicalNumberOfCells();
//		System.out.println(row+" --- "+colom);
//		Object[][]obj1=new Object[row][colom];
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<colom;j++)
			{
				String str=sh.getRow(i).getCell(j).toString();
				double num=Double.valueOf(str);
				if (num%2==0)
				{
					System.out.println(num+" is the even number");
					
				}
				else
				{
					System.out.println(num+"is the odd number");
					
				}
				
			}
		}
		
	}

}



