package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class PrimeNumber 
{
	@Test
	public void readExcel() throws InterruptedException, IOException
	{

		FileInputStream fls=new FileInputStream("D:\\Selenium\\Book1.xlsx"); 
		Workbook wb=WorkbookFactory.create(fls);
		Sheet sh = wb.getSheet("Sheet1");
		
		int row=sh.getPhysicalNumberOfRows();
		int colom=sh.getRow(0).getPhysicalNumberOfCells();
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<colom;j++)
			{
				Float l=Float.parseFloat(sh.getRow(i).getCell(j).toString());
				if (l%2==0)
					System.out.println("Prime"+l);
					
			}
		}
		
	}
	public boolean isprime(float n)
	{
		int cnt=0;
		if(n<=2) return false;
		
		for(int i=0;i<=n/2;i++)
		{
			if(n%i==0)
				cnt++;
		}
		if(cnt>1) return false;
		else  return true;
			
	}
}
